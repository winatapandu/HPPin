import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Antarmuka grafis (GUI) HPPin berbasis JavaFX.
 *
 * Tahap 1 : Layout (GridPane, VBox, HBox) + form input (Label, TextField, Button).
 * Tahap 2 : Event handling dengan setOnAction().
 * Tahap 3 : Validasi input (Alert untuk kolom kosong, try-catch untuk format angka).
 *
 * Seluruh logika perhitungan tetap memakai kelas OOP yang sudah ada
 * (Produk, KomponenBiaya + subclass-nya, RiwayatPerhitungan).
 */
public class HPPinApp extends Application {

    private static final String BAHAN = "Bahan Baku";
    private static final String TENAGA = "Tenaga Kerja";
    private static final String OPERASIONAL = "Operasional";

    private static final Locale ID = Locale.forLanguageTag("id-ID");

    // ===== Data (disimpan selama aplikasi berjalan) =====
    private final ObservableList<Produk> daftarProduk = FXCollections.observableArrayList();
    private final List<RiwayatPerhitungan> riwayat = new ArrayList<>();
    private int nomorProduk = 1;

    // ===== Komponen tab Produk =====
    private TextField tfNamaProduk;
    private TextField tfJumlahProduk;
    private TextArea taDaftarProduk;

    // ===== Komponen tab Biaya =====
    private ComboBox<Produk> cbProdukBiaya;
    private ComboBox<String> cbJenisBiaya;
    private Label lblBiaya1;
    private Label lblBiaya2;
    private Label lblBiaya3;
    private TextField tfBiaya1;
    private TextField tfBiaya2;
    private TextField tfBiaya3;
    private TextArea taDaftarBiaya;

    // ===== Komponen tab Hitung HPP =====
    private ComboBox<Produk> cbProdukHitung;
    private TextField tfTarget;
    private TextArea taHasil;

    // ===== Komponen tab Riwayat =====
    private TextArea taRiwayat;

    @Override
    public void start(Stage stage) {
        Label judul = new Label("HPPin - Perhitungan Harga Pokok Produksi UMKM");
        judul.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TabPane tabPane = new TabPane();
        tabPane.getTabs().add(buatTab("Produk", buatTabProduk()));
        tabPane.getTabs().add(buatTab("Biaya Produksi", buatTabBiaya()));
        tabPane.getTabs().add(buatTab("Hitung HPP", buatTabHitung()));
        tabPane.getTabs().add(buatTab("Riwayat", buatTabRiwayat()));

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.getChildren().addAll(judul, tabPane);

        stage.setTitle("HPPin");
        stage.setScene(new Scene(root, 720, 560));
        stage.show();

        perbaruiDaftarProduk();
        perbaruiDaftarBiaya();
        perbaruiRiwayat();
    }

    private Tab buatTab(String judul, VBox isi) {
        Tab tab = new Tab(judul, isi);
        tab.setClosable(false);
        return tab;
    }

    // =====================================================================
    // TAHAP 1: DESAIN ANTARMUKA
    // =====================================================================

    /** Tab 1: form tambah produk (GridPane) + daftar produk. */
    private VBox buatTabProduk() {
        tfNamaProduk = new TextField();
        tfNamaProduk.setPromptText("contoh: Keripik Singkong");
        tfJumlahProduk = new TextField();
        tfJumlahProduk.setPromptText("contoh: 100");

        Button btnTambah = new Button("Tambah Produk");
        Button btnBersihkan = new Button("Bersihkan");

        // Tahap 2: event handling
        btnTambah.setOnAction(e -> aksiTambahProduk());
        btnBersihkan.setOnAction(e -> {
            tfNamaProduk.clear();
            tfJumlahProduk.clear();
        });

        GridPane form = buatGrid();
        form.add(new Label("Nama produk:"), 0, 0);
        form.add(tfNamaProduk, 1, 0);
        form.add(new Label("Jumlah produk yang dihasilkan:"), 0, 1);
        form.add(tfJumlahProduk, 1, 1);

        HBox tombol = new HBox(10);
        tombol.getChildren().addAll(btnTambah, btnBersihkan);
        form.add(tombol, 1, 2);

        taDaftarProduk = buatTextAreaHasil();

        VBox box = buatKotakTab();
        box.getChildren().addAll(form, new Label("Daftar produk:"), taDaftarProduk);
        return box;
    }

    /** Tab 2: form tambah biaya produksi. Label/field berubah sesuai jenis biaya. */
    private VBox buatTabBiaya() {
        cbProdukBiaya = new ComboBox<>();
        cbProdukBiaya.setItems(daftarProduk);
        cbProdukBiaya.setPromptText("Pilih produk");
        cbProdukBiaya.setPrefWidth(300);

        cbJenisBiaya = new ComboBox<>();
        cbJenisBiaya.getItems().addAll(BAHAN, TENAGA, OPERASIONAL);
        cbJenisBiaya.setValue(BAHAN);
        cbJenisBiaya.setPrefWidth(300);

        lblBiaya1 = new Label();
        lblBiaya2 = new Label();
        lblBiaya3 = new Label();
        tfBiaya1 = new TextField();
        tfBiaya2 = new TextField();
        tfBiaya3 = new TextField();

        Button btnTambah = new Button("Tambah Biaya");
        Button btnBersihkan = new Button("Bersihkan");

        // Tahap 2: event handling
        cbProdukBiaya.setOnAction(e -> perbaruiDaftarBiaya());
        cbJenisBiaya.setOnAction(e -> sesuaikanFormBiaya());
        btnTambah.setOnAction(e -> aksiTambahBiaya());
        btnBersihkan.setOnAction(e -> bersihkanFormBiaya());

        GridPane form = buatGrid();
        form.add(new Label("Produk:"), 0, 0);
        form.add(cbProdukBiaya, 1, 0);
        form.add(new Label("Jenis biaya:"), 0, 1);
        form.add(cbJenisBiaya, 1, 1);
        form.add(lblBiaya1, 0, 2);
        form.add(tfBiaya1, 1, 2);
        form.add(lblBiaya2, 0, 3);
        form.add(tfBiaya2, 1, 3);
        form.add(lblBiaya3, 0, 4);
        form.add(tfBiaya3, 1, 4);

        HBox tombol = new HBox(10);
        tombol.getChildren().addAll(btnTambah, btnBersihkan);
        form.add(tombol, 1, 5);

        taDaftarBiaya = buatTextAreaHasil();

        VBox box = buatKotakTab();
        box.getChildren().addAll(form, new Label("Biaya produksi pada produk terpilih:"), taDaftarBiaya);

        sesuaikanFormBiaya();
        return box;
    }

    /** Tab 3: input target keuntungan dan hasil perhitungan HPP. */
    private VBox buatTabHitung() {
        cbProdukHitung = new ComboBox<>();
        cbProdukHitung.setItems(daftarProduk);
        cbProdukHitung.setPromptText("Pilih produk");
        cbProdukHitung.setPrefWidth(300);

        tfTarget = new TextField();
        tfTarget.setPromptText("contoh: 30");

        Button btnHitung = new Button("Hitung HPP dan Harga Jual");

        // Tahap 2: event handling
        btnHitung.setOnAction(e -> aksiHitungHPP());

        GridPane form = buatGrid();
        form.add(new Label("Produk:"), 0, 0);
        form.add(cbProdukHitung, 1, 0);
        form.add(new Label("Target keuntungan (%):"), 0, 1);
        form.add(tfTarget, 1, 1);
        form.add(btnHitung, 1, 2);

        taHasil = buatTextAreaHasil();

        VBox box = buatKotakTab();
        box.getChildren().addAll(form, new Label("Hasil perhitungan:"), taHasil);
        return box;
    }

    /** Tab 4: riwayat perhitungan. */
    private VBox buatTabRiwayat() {
        taRiwayat = buatTextAreaHasil();

        VBox box = buatKotakTab();
        box.getChildren().addAll(new Label("Riwayat perhitungan:"), taRiwayat);
        return box;
    }

    private GridPane buatGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(5));
        return grid;
    }

    private VBox buatKotakTab() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(15));
        return box;
    }

    private TextArea buatTextAreaHasil() {
        TextArea area = new TextArea();
        area.setEditable(false);
        area.setPrefRowCount(10);
        area.setStyle("-fx-font-family: 'monospaced';");
        return area;
    }

    // =====================================================================
    // TAHAP 2 + 3: EVENT HANDLING DAN VALIDASI
    // =====================================================================

    private void aksiTambahProduk() {
        String nama = tfNamaProduk.getText().trim();
        String jumlahTeks = tfJumlahProduk.getText().trim();

        // Validasi 1: kolom kosong -> Alert peringatan
        if (nama.isEmpty() || jumlahTeks.isEmpty()) {
            tampilkanAlert(AlertType.WARNING, "Data belum lengkap",
                    "Nama produk dan jumlah produksi wajib diisi.");
            return;
        }

        // Validasi 2: format angka -> try-catch
        try {
            int jumlah = parseBulat(jumlahTeks, "Jumlah produksi");
            Produk produk = new Produk(nomorProduk, nama, jumlah);
            nomorProduk++;
            daftarProduk.add(produk);

            tfNamaProduk.clear();
            tfJumlahProduk.clear();
            perbaruiDaftarProduk();
            tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Produk \"" + produk.getNama() + "\" berhasil ditambahkan.");
        } catch (NumberFormatException e) {
            tampilkanAlert(AlertType.ERROR, "Format angka salah", e.getMessage());
        } catch (IllegalArgumentException e) {
            tampilkanAlert(AlertType.ERROR, "Data tidak valid", e.getMessage());
        }
    }

    private void aksiTambahBiaya() {
        Produk produk = cbProdukBiaya.getValue();
        if (produk == null) {
            tampilkanAlert(AlertType.WARNING, "Produk belum dipilih",
                    "Pilih produk terlebih dahulu. Jika belum ada, tambahkan di tab Produk.");
            return;
        }

        String jenis = cbJenisBiaya.getValue();
        boolean butuhKolom3 = !OPERASIONAL.equals(jenis);
        String t1 = tfBiaya1.getText().trim();
        String t2 = tfBiaya2.getText().trim();
        String t3 = tfBiaya3.getText().trim();

        // Validasi 1: kolom kosong -> Alert peringatan
        if (t1.isEmpty() || t2.isEmpty() || (butuhKolom3 && t3.isEmpty())) {
            tampilkanAlert(AlertType.WARNING, "Data belum lengkap",
                    "Semua kolom pada form biaya wajib diisi.");
            return;
        }

        // Validasi 2: format angka -> try-catch
        try {
            KomponenBiaya biaya; // referensi superclass (polymorphism)
            switch (jenis) {
                case BAHAN:
                    biaya = new BiayaBahanBaku(t1,
                            parseDesimal(t2, "Jumlah pemakaian"),
                            parseDesimal(t3, "Harga per satuan"));
                    break;
                case TENAGA:
                    biaya = new BiayaTenagaKerja(t1,
                            parseDesimal(t2, "Jumlah jam kerja"),
                            parseDesimal(t3, "Upah per jam"));
                    break;
                default:
                    biaya = new BiayaOperasional(t1, parseDesimal(t2, "Nominal biaya"));
                    break;
            }
            produk.tambahBiaya(biaya);

            bersihkanFormBiaya();
            perbaruiDaftarBiaya();
            tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Biaya " + biaya.getJenisBiaya() + " berhasil ditambahkan ke \""
                            + produk.getNama() + "\".");
        } catch (NumberFormatException e) {
            tampilkanAlert(AlertType.ERROR, "Format angka salah", e.getMessage());
        } catch (IllegalArgumentException e) {
            tampilkanAlert(AlertType.ERROR, "Data tidak valid", e.getMessage());
        }
    }

    private void aksiHitungHPP() {
        Produk produk = cbProdukHitung.getValue();
        if (produk == null) {
            tampilkanAlert(AlertType.WARNING, "Produk belum dipilih",
                    "Pilih produk yang akan dihitung HPP-nya.");
            return;
        }

        String targetTeks = tfTarget.getText().trim();
        if (targetTeks.isEmpty()) {
            tampilkanAlert(AlertType.WARNING, "Data belum lengkap",
                    "Target keuntungan (%) wajib diisi.");
            return;
        }

        if (produk.getDaftarBiaya().isEmpty()) {
            tampilkanAlert(AlertType.WARNING, "Biaya belum ada",
                    "Produk ini belum memiliki biaya produksi. Tambahkan biaya di tab Biaya Produksi.");
            return;
        }

        try {
            double target = parseDesimal(targetTeks, "Target keuntungan");
            double total = produk.hitungTotalBiaya();
            double hpp = produk.hitungHPP();
            double hargaJual = produk.hitungHargaJual(target); // melempar exception jika negatif
            double untungPerUnit = hargaJual - hpp;

            StringBuilder sb = new StringBuilder();
            sb.append("Produk              : ").append(produk.getNama()).append("\n");
            sb.append("Jumlah produksi     : ").append(produk.getJumlahProduksi()).append("\n");
            sb.append("----------------------------------------\n");
            for (KomponenBiaya b : produk.getDaftarBiaya()) {
                sb.append(String.format(ID, "%-14s %-18s Rp%,.2f%n",
                        b.getJenisBiaya(), b.getKeterangan(), b.hitungBiaya()));
            }
            sb.append("----------------------------------------\n");
            sb.append(String.format(ID, "Total biaya produksi: Rp%,.2f%n", total));
            sb.append(String.format(ID, "HPP per unit        : Rp%,.2f%n", hpp));
            sb.append(String.format(ID, "Target keuntungan   : %.2f%%%n", target));
            sb.append(String.format(ID, "Rekomendasi harga   : Rp%,.2f%n", hargaJual));
            sb.append(String.format(ID, "Keuntungan per unit : Rp%,.2f%n", untungPerUnit));
            sb.append(String.format(ID, "Estimasi total laba : Rp%,.2f%n",
                    untungPerUnit * produk.getJumlahProduksi()));
            taHasil.setText(sb.toString());

            riwayat.add(new RiwayatPerhitungan(produk, target));
            perbaruiRiwayat();
        } catch (NumberFormatException e) {
            tampilkanAlert(AlertType.ERROR, "Format angka salah", e.getMessage());
        } catch (IllegalArgumentException e) {
            tampilkanAlert(AlertType.ERROR, "Data tidak valid", e.getMessage());
        }
    }

    // =====================================================================
    // METHOD BANTU
    // =====================================================================

    /** Mengubah label/kolom form biaya sesuai jenis biaya yang dipilih. */
    private void sesuaikanFormBiaya() {
        String jenis = cbJenisBiaya.getValue();
        if (BAHAN.equals(jenis)) {
            lblBiaya1.setText("Nama bahan:");
            lblBiaya2.setText("Jumlah pemakaian:");
            lblBiaya3.setText("Harga per satuan (Rp):");
            tampilkanKolom3(true);
        } else if (TENAGA.equals(jenis)) {
            lblBiaya1.setText("Keterangan tenaga kerja:");
            lblBiaya2.setText("Jumlah jam kerja:");
            lblBiaya3.setText("Upah per jam (Rp):");
            tampilkanKolom3(true);
        } else {
            lblBiaya1.setText("Keterangan operasional:");
            lblBiaya2.setText("Nominal biaya (Rp):");
            tampilkanKolom3(false);
        }
        tfBiaya3.clear();
    }

    private void tampilkanKolom3(boolean tampil) {
        lblBiaya3.setVisible(tampil);
        lblBiaya3.setManaged(tampil);
        tfBiaya3.setVisible(tampil);
        tfBiaya3.setManaged(tampil);
    }

    private void bersihkanFormBiaya() {
        tfBiaya1.clear();
        tfBiaya2.clear();
        tfBiaya3.clear();
    }

    private void perbaruiDaftarProduk() {
        if (daftarProduk.isEmpty()) {
            taDaftarProduk.setText("Belum ada produk. Tambahkan produk terlebih dahulu.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Produk p : daftarProduk) {
            sb.append("ID: ").append(p.getId())
                    .append(" | Nama: ").append(p.getNama())
                    .append(" | Jumlah produksi: ").append(p.getJumlahProduksi())
                    .append(" | Komponen biaya: ").append(p.getDaftarBiaya().size())
                    .append("\n");
        }
        taDaftarProduk.setText(sb.toString());
    }

    private void perbaruiDaftarBiaya() {
        Produk produk = cbProdukBiaya.getValue();
        if (produk == null) {
            taDaftarBiaya.setText("Pilih produk untuk melihat daftar biayanya.");
            return;
        }
        if (produk.getDaftarBiaya().isEmpty()) {
            taDaftarBiaya.setText("Produk ini belum memiliki biaya produksi.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (KomponenBiaya b : produk.getDaftarBiaya()) {
            sb.append(String.format(ID, "%-14s %-18s Rp%,.2f%n",
                    b.getJenisBiaya(), b.getKeterangan(), b.hitungBiaya()));
        }
        sb.append("----------------------------------------\n");
        sb.append(String.format(ID, "Total: Rp%,.2f%n", produk.hitungTotalBiaya()));
        taDaftarBiaya.setText(sb.toString());
        perbaruiDaftarProduk(); // jumlah komponen biaya ikut diperbarui
    }

    private void perbaruiRiwayat() {
        if (riwayat.isEmpty()) {
            taRiwayat.setText("Belum ada riwayat perhitungan.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < riwayat.size(); i++) {
            sb.append("Riwayat ke-").append(i + 1).append("\n");
            sb.append(riwayat.get(i).getRingkasan());
        }
        taRiwayat.setText(sb.toString());
    }

    /** Mengubah teks menjadi bilangan bulat; melempar NumberFormatException berpesan jelas. */
    private int parseBulat(String teks, String namaField) {
        try {
            return Integer.parseInt(teks.trim());
        } catch (NumberFormatException e) {
            throw new NumberFormatException(namaField + " harus berupa angka bulat (contoh: 100).");
        }
    }

    /** Mengubah teks menjadi bilangan desimal; koma dianggap titik desimal. */
    private double parseDesimal(String teks, String namaField) {
        try {
            double nilai = Double.parseDouble(teks.trim().replace(",", "."));
            if (!Double.isFinite(nilai)) {
                throw new NumberFormatException();
            }
            return nilai;
        } catch (NumberFormatException e) {
            throw new NumberFormatException(namaField + " harus berupa angka (contoh: 2500 atau 2.5).");
        }
    }

    private void tampilkanAlert(AlertType tipe, String judul, String pesan) {
        Alert alert = new Alert(tipe);
        alert.setTitle(judul);
        alert.setHeaderText(judul);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
