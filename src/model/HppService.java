package com.mycompany.hppin.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Lapisan model yang mengelola produk, biaya, dan perhitungan bisnis HPP.
 */
public class HppService {
    private final Map<Integer, Product> products = new LinkedHashMap<>();
    private final List<CalculationResult> history = new ArrayList<>();
    private int nextProductId = 1;

    /**
     * Menambahkan produk baru.
     *
     * @param name nama produk
     * @param quantity jumlah produksi
     * @return produk yang berhasil dibuat
     * @throws IllegalArgumentException jika data produk tidak valid
     */
    public Product addProduct(String name, int quantity) {
        Product product = new Product(nextProductId++, name, quantity);
        products.put(product.getId(), product);
        return product;
    }

    /**
     * Mengambil produk berdasarkan ID.
     *
     * @param productId ID produk
     * @return produk yang ditemukan
     * @throws IllegalArgumentException jika produk tidak ditemukan
     */
    public Product getProduct(int productId) {
        Product product = products.get(productId);
        if (product == null) {
            throw new IllegalArgumentException("Produk tidak ditemukan. Pilih produk yang tersedia.");
        }
        return product;
    }

    /**
     * Mengambil seluruh produk sebagai daftar hanya-baca.
     *
     * @return daftar produk
     */
    public List<Product> getProducts() {
        return Collections.unmodifiableList(new ArrayList<>(products.values()));
    }

    /**
     * Menambahkan biaya bahan baku ke produk.
     *
     * @param productId ID produk tujuan
     * @param name nama bahan
     * @param quantity jumlah pemakaian
     * @param unitPrice harga satuan
     */
    public void addMaterialCost(int productId, String name, double quantity, double unitPrice) {
        getProduct(productId).addCost(new MaterialCost(name, quantity, unitPrice));
    }

    /**
     * Menambahkan biaya tenaga kerja ke produk.
     *
     * @param productId ID produk tujuan
     * @param description keterangan pekerjaan
     * @param hours jumlah jam kerja
     * @param hourlyRate upah per jam
     */
    public void addLaborCost(int productId, String description, double hours, double hourlyRate) {
        getProduct(productId).addCost(new LaborCost(description, hours, hourlyRate));
    }

    /**
     * Menambahkan biaya operasional ke produk.
     *
     * @param productId ID produk tujuan
     * @param description keterangan biaya
     * @param amount nominal biaya
     */
    public void addOperationalCost(int productId, String description, double amount) {
        getProduct(productId).addCost(new OperationalCost(description, amount));
    }

    /**
     * Menghitung HPP dan menyimpan hasilnya ke riwayat.
     *
     * @param productId ID produk yang dihitung
     * @param profitPercent target keuntungan dalam persen
     * @return hasil perhitungan
     */
    public CalculationResult calculate(int productId, double profitPercent) {
        Product product = getProduct(productId);
        CalculationResult result = new CalculationResult(product, profitPercent);
        history.add(result);
        return result;
    }

    /**
     * Mengambil riwayat perhitungan sebagai daftar hanya-baca.
     *
     * @return daftar hasil perhitungan
     */
    public List<CalculationResult> getHistory() {
        return Collections.unmodifiableList(new ArrayList<>(history));
    }
}
