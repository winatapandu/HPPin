package com.mycompany.hppin.view;

import com.mycompany.hppin.controller.HppController;
import com.mycompany.hppin.model.CalculationResult;
import com.mycompany.hppin.model.HppService;
import com.mycompany.hppin.model.Product;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.List;

/**
 * View JavaFX HPPin. Kelas ini hanya mengatur tampilan dan meneruskan event
 * pengguna kepada HppController; perhitungan bisnis berada di Model.
 */
public class HppView extends Application {
    private static final int WINDOW_WIDTH = 780;
    private static final int WINDOW_HEIGHT = 600;

    private final HppController controller = new HppController(new HppService());

    private final ComboBox<Product> productForCost = new ComboBox<>();
    private final ComboBox<String> costType = new ComboBox<>();
    private final ComboBox<Product> productForCalculation = new ComboBox<>();
    private final TextField productName = new TextField();
    private final TextField productionQuantity = new TextField();
    private final TextField costDescription = new TextField();
    private final TextField costValueOne = new TextField();
    private final TextField costValueTwo = new TextField();
    private final TextField profitPercent = new TextField();
    private final Label costLabelOne = new Label("Jumlah pemakaian:");
    private final Label costLabelTwo = new Label("Harga per satuan (Rp):");
    private final TextArea productOutput = new TextArea();
    private final TextArea costOutput = new TextArea();
    private final TextArea calculationOutput = new TextArea();
    private final TextArea historyOutput = new TextArea();

    /**
     * Menampilkan jendela utama aplikasi.
     *
     * @param stage jendela utama JavaFX
     */
    @Override
    public void start(Stage stage) {
        Label heading = new Label("HPPin | Sistem Perhitungan HPP UMKM");
        heading.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TabPane tabs = new TabPane(
                createTab("Produk", createProductTab()),
                createTab("Biaya Produksi", createCostTab()),
                createTab("Hitung HPP", createCalculationTab()),
                createTab("Riwayat", createHistoryTab())
        );

        Label footer = new Label("Kelola biaya produksi dan tentukan rekomendasi harga jual.");
        VBox root = new VBox(12, heading, footer, tabs);
        root.setPadding(new Insets(18));

        stage.setTitle("HPPin - UMKM");
        stage.setMinWidth(650);
        stage.setMinHeight(500);
        stage.setScene(new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT));
        stage.show();
        refreshAll();
    }

    private Tab createTab(String title, VBox content) {
        Tab tab = new Tab(title, content);
        tab.setClosable(false);
        return tab;
    }

    private VBox createProductTab() {
        productName.setPromptText("Contoh: Keripik Pisang");
        productionQuantity.setPromptText("Contoh: 50");
        Button addButton = new Button("Tambah Produk");
        Button clearButton = new Button("Bersihkan");
        addButton.setOnAction(event -> addProduct());
        clearButton.setOnAction(event -> {
            productName.clear();
            productionQuantity.clear();
        });

        GridPane form = createGrid();
        form.addRow(0, new Label("Nama produk:"), productName);
        form.addRow(1, new Label("Jumlah produksi:"), productionQuantity);
        form.addRow(2, addButton, clearButton);
        configureOutput(productOutput);
        return createContent(form, new Label("Daftar produk:"), productOutput);
    }

    private VBox createCostTab() {
        productForCost.setPromptText("Pilih produk");
        productForCost.setMaxWidth(Double.MAX_VALUE);
        costType.setItems(FXCollections.observableArrayList(
                "Bahan Baku", "Tenaga Kerja", "Operasional"));
        costType.getSelectionModel().selectFirst();
        costType.setMaxWidth(Double.MAX_VALUE);

        costDescription.setPromptText("Contoh: Tepung / Upah memasak / Kemasan");
        costValueOne.setPromptText("Masukkan angka");
        costValueTwo.setPromptText("Masukkan angka");
        costType.setOnAction(event -> updateCostLabels());

        Button addButton = new Button("Tambah Biaya");
        addButton.setOnAction(event -> addCost());

        GridPane form = createGrid();
        form.addRow(0, new Label("Produk:"), productForCost);
        form.addRow(1, new Label("Jenis biaya:"), costType);
        form.addRow(2, new Label("Keterangan:"), costDescription);
        form.addRow(3, costLabelOne, costValueOne);
        form.addRow(4, costLabelTwo, costValueTwo);
        form.add(addButton, 1, 5);

        configureOutput(costOutput);
        updateCostLabels();
        return createContent(form, new Label("Komponen biaya produk terpilih:"), costOutput);
    }

    private VBox createCalculationTab() {
        productForCalculation.setPromptText("Pilih produk");
        productForCalculation.setMaxWidth(Double.MAX_VALUE);
        profitPercent.setPromptText("Contoh: 30");

        Button calculateButton = new Button("Hitung HPP dan Harga Jual");
        calculateButton.setOnAction(event -> calculateHpp());

        GridPane form = createGrid();
        form.addRow(0, new Label("Produk:"), productForCalculation);
        form.addRow(1, new Label("Target keuntungan (%):"), profitPercent);
        form.add(calculateButton, 1, 2);

        configureOutput(calculationOutput);
        return createContent(form, new Label("Hasil perhitungan:"), calculationOutput);
    }

    private VBox createHistoryTab() {
        configureOutput(historyOutput);
        return createContent(new Label("Riwayat perhitungan HPP:"), historyOutput);
    }

    private GridPane createGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setPadding(new Insets(12));
        return grid;
    }

    private VBox createContent(javafx.scene.Node... nodes) {
        VBox box = new VBox(12, nodes);
        box.setPadding(new Insets(16));
        return box;
    }

    private void configureOutput(TextArea area) {
        area.setEditable(false);
        area.setWrapText(true);
        area.setPrefRowCount(12);
    }

    private void updateCostLabels() {
        String selected = costType.getValue();
        boolean operational = "Operasional".equals(selected);
        costLabelOne.setText(operational ? "Nominal biaya (Rp):" :
                ("Bahan Baku".equals(selected) ? "Jumlah pemakaian:" : "Jumlah jam kerja:"));
        costLabelTwo.setText(operational ? " " :
                ("Bahan Baku".equals(selected) ? "Harga per satuan (Rp):" : "Upah per jam (Rp):"));
        costValueTwo.setDisable(operational);
        if (operational) {
            costValueTwo.clear();
        }
    }

    private void addProduct() {
        runSafely(() -> {
            Product product = controller.addProduct(productName.getText(), productionQuantity.getText());
            productName.clear();
            productionQuantity.clear();
            refreshAll();
            showAlert(Alert.AlertType.INFORMATION, "Berhasil",
                    "Produk " + product.getName() + " berhasil ditambahkan.");
        });
    }

    private void addCost() {
        runSafely(() -> {
            Product selected = productForCost.getValue();
            if (selected == null) {
                throw new IllegalArgumentException("Tambahkan dan pilih produk terlebih dahulu.");
            }
            String description = costDescription.getText();
            String first = costValueOne.getText();
            String second = costValueTwo.getText();
            switch (costType.getValue()) {
                case "Bahan Baku" -> controller.addMaterialCost(selected.getId(), description, first, second);
                case "Tenaga Kerja" -> controller.addLaborCost(selected.getId(), description, first, second);
                case "Operasional" -> controller.addOperationalCost(selected.getId(), description, first);
                default -> throw new IllegalArgumentException("Pilih jenis biaya yang tersedia.");
            }
            costDescription.clear();
            costValueOne.clear();
            costValueTwo.clear();
            refreshCostOutput();
            showAlert(Alert.AlertType.INFORMATION, "Berhasil", "Komponen biaya berhasil ditambahkan.");
        });
    }

    private void calculateHpp() {
        runSafely(() -> {
            Product selected = productForCalculation.getValue();
            if (selected == null) {
                throw new IllegalArgumentException("Pilih produk terlebih dahulu.");
            }
            CalculationResult result = controller.calculate(selected.getId(), profitPercent.getText());
            calculationOutput.setText(result.toDisplayText());
            refreshHistory();
        });
    }

    private void runSafely(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException | IllegalStateException exception) {
            showAlert(Alert.AlertType.WARNING, "Periksa input", exception.getMessage());
        } catch (RuntimeException exception) {
            showAlert(Alert.AlertType.ERROR, "Terjadi kesalahan", "Operasi gagal. Periksa kembali data yang dimasukkan.");
        }
    }

    private void refreshAll() {
        List<Product> products = controller.getProducts();
        productForCost.setItems(FXCollections.observableArrayList(products));
        productForCalculation.setItems(FXCollections.observableArrayList(products));
        refreshProductOutput();
        refreshCostOutput();
        refreshHistory();
    }

    private void refreshProductOutput() {
        StringBuilder text = new StringBuilder();
        for (Product product : controller.getProducts()) {
            text.append(product).append(System.lineSeparator());
        }
        productOutput.setText(text.length() == 0 ? "Belum ada produk." : text.toString());
    }

    private void refreshCostOutput() {
        Product selected = productForCost.getValue();
        if (selected == null) {
            costOutput.setText("Pilih produk untuk melihat komponen biayanya.");
            return;
        }
        StringBuilder text = new StringBuilder();
        selected.getCosts().forEach(cost -> text.append(cost.getType()).append(" | ")
                .append(cost.getDescription()).append(" | Rp")
                .append(String.format("%,.2f", cost.calculate())).append(System.lineSeparator()));
        costOutput.setText(text.length() == 0 ? "Belum ada biaya untuk produk ini." : text.toString());
    }

    private void refreshHistory() {
        StringBuilder text = new StringBuilder();
        for (CalculationResult result : controller.getHistory()) {
            text.append(result.toDisplayText()).append(System.lineSeparator())
                    .append("----------------------------------------").append(System.lineSeparator());
        }
        historyOutput.setText(text.length() == 0 ? "Belum ada riwayat perhitungan." : text.toString());
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
