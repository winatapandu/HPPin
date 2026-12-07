package com.mycompany.hppin.controller;

import com.mycompany.hppin.model.CalculationResult;
import com.mycompany.hppin.model.HppService;
import com.mycompany.hppin.model.Product;
import java.util.List;

/**
 * Controller yang menerima input dari View dan meneruskannya ke Model.
 * Controller juga melakukan validasi format input dari form.
 */
public class HppController {
    private final HppService service;

    /**
     * Membuat controller dengan service model.
     *
     * @param service layanan perhitungan HPP
     * @throws IllegalArgumentException jika service null
     */
    public HppController(HppService service) {
        if (service == null) {
            throw new IllegalArgumentException("Service tidak boleh null.");
        }
        this.service = service;
    }

    /**
     * Menambahkan produk berdasarkan teks dari form.
     *
     * @param name nama produk
     * @param quantityText jumlah produksi dalam bentuk teks
     * @return produk yang dibuat
     * @throws IllegalArgumentException jika input tidak valid
     */
    public Product addProduct(String name, String quantityText) {
        int quantity = parsePositiveInteger(quantityText, "Jumlah produksi");
        return service.addProduct(name, quantity);
    }

    /**
     * Menambahkan komponen biaya bahan baku.
     *
     * @param productId ID produk
     * @param name nama bahan
     * @param quantityText jumlah pemakaian
     * @param unitPriceText harga satuan
     */
    public void addMaterialCost(int productId, String name, String quantityText, String unitPriceText) {
        service.addMaterialCost(productId, name,
                parsePositiveDecimal(quantityText, "Jumlah pemakaian"),
                parseNonNegativeDecimal(unitPriceText, "Harga satuan"));
    }

    /**
     * Menambahkan komponen biaya tenaga kerja.
     *
     * @param productId ID produk
     * @param description keterangan pekerjaan
     * @param hoursText jumlah jam kerja
     * @param rateText upah per jam
     */
    public void addLaborCost(int productId, String description, String hoursText, String rateText) {
        service.addLaborCost(productId, description,
                parsePositiveDecimal(hoursText, "Jumlah jam kerja"),
                parseNonNegativeDecimal(rateText, "Upah per jam"));
    }

    /**
     * Menambahkan biaya operasional.
     *
     * @param productId ID produk
     * @param description keterangan biaya
     * @param amountText nominal biaya
     */
    public void addOperationalCost(int productId, String description, String amountText) {
        service.addOperationalCost(productId, description,
                parseNonNegativeDecimal(amountText, "Nominal biaya"));
    }

    /**
     * Menghitung HPP dan menyimpan hasil ke riwayat.
     *
     * @param productId ID produk
     * @param profitText target keuntungan dalam persen
     * @return hasil perhitungan
     */
    public CalculationResult calculate(int productId, String profitText) {
        double profit = parseNonNegativeDecimal(profitText, "Target keuntungan");
        if (profit > 500) {
            throw new IllegalArgumentException("Target keuntungan maksimal 500 persen.");
        }
        return service.calculate(productId, profit);
    }

    /**
     * Mengambil daftar produk untuk ditampilkan oleh View.
     *
     * @return daftar produk
     */
    public List<Product> getProducts() {
        return service.getProducts();
    }

    /**
     * Mengambil riwayat perhitungan untuk ditampilkan oleh View.
     *
     * @return daftar hasil perhitungan
     */
    public List<CalculationResult> getHistory() {
        return service.getHistory();
    }

    private int parsePositiveInteger(String text, String fieldName) {
        try {
            int value = Integer.parseInt(requireText(text, fieldName));
            if (value <= 0) {
                throw new IllegalArgumentException(fieldName + " harus lebih dari 0.");
            }
            return value;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " harus berupa bilangan bulat.", exception);
        }
    }

    private double parsePositiveDecimal(String text, String fieldName) {
        double value = parseDecimal(text, fieldName);
        if (value <= 0) {
            throw new IllegalArgumentException(fieldName + " harus lebih dari 0.");
        }
        return value;
    }

    private double parseNonNegativeDecimal(String text, String fieldName) {
        double value = parseDecimal(text, fieldName);
        if (value < 0) {
            throw new IllegalArgumentException(fieldName + " tidak boleh negatif.");
        }
        return value;
    }

    private double parseDecimal(String text, String fieldName) {
        try {
            double value = Double.parseDouble(requireText(text, fieldName).replace(',', '.'));
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException(fieldName + " harus berupa angka yang valid.");
            }
            return value;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " harus berupa angka.", exception);
        }
    }

    private String requireText(String text, String fieldName) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException(fieldName + " wajib diisi.");
        }
        return text.trim();
    }
}
