package com.mycompany.hppin.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Menyimpan data produk dan seluruh komponen biaya produksinya.
 */
public class Product {
    private final int id;
    private final String name;
    private final int productionQuantity;
    private final List<ProductionCost> costs = new ArrayList<>();

    /**
     * Membuat produk baru.
     *
     * @param id identitas produk
     * @param name nama produk
     * @param productionQuantity jumlah produk yang dihasilkan
     * @throws IllegalArgumentException jika data produk tidak valid
     */
    public Product(int id, String name, int productionQuantity) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID produk harus lebih dari 0.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama produk wajib diisi.");
        }
        if (productionQuantity <= 0) {
            throw new IllegalArgumentException("Jumlah produksi harus lebih dari 0.");
        }
        this.id = id;
        this.name = name.trim();
        this.productionQuantity = productionQuantity;
    }

    /**
     * Mengambil ID produk.
     *
     * @return ID produk
     */
    public int getId() {
        return id;
    }

    /**
     * Mengambil nama produk.
     *
     * @return nama produk
     */
    public String getName() {
        return name;
    }

    /**
     * Mengambil jumlah produksi.
     *
     * @return jumlah produk yang dihasilkan
     */
    public int getProductionQuantity() {
        return productionQuantity;
    }

    /**
     * Mengambil daftar biaya dalam bentuk hanya-baca.
     *
     * @return daftar komponen biaya
     */
    public List<ProductionCost> getCosts() {
        return Collections.unmodifiableList(costs);
    }

    /**
     * Menambahkan komponen biaya ke produk.
     *
     * @param cost komponen biaya
     * @throws IllegalArgumentException jika komponen biaya null
     */
    public void addCost(ProductionCost cost) {
        if (cost == null) {
            throw new IllegalArgumentException("Komponen biaya tidak boleh kosong.");
        }
        costs.add(cost);
    }

    /**
     * Menghitung total seluruh biaya produksi.
     *
     * @return total biaya produksi
     */
    public double calculateTotalCost() {
        double total = 0;
        for (ProductionCost cost : costs) {
            total += cost.calculate();
        }
        return total;
    }

    /**
     * Menghitung harga pokok produksi per unit.
     *
     * @return HPP per unit
     * @throws IllegalStateException jika belum ada biaya produksi
     */
    public double calculateHpp() {
        double total = calculateTotalCost();
        if (total <= 0) {
            throw new IllegalStateException("Tambahkan biaya produksi sebelum menghitung HPP.");
        }
        return total / productionQuantity;
    }

    /**
     * Menghitung rekomendasi harga jual berdasarkan persentase keuntungan.
     *
     * @param profitPercent persentase keuntungan
     * @return rekomendasi harga jual per unit
     * @throws IllegalArgumentException jika persentase negatif atau tidak valid
     */
    public double calculateSellingPrice(double profitPercent) {
        if (!Double.isFinite(profitPercent) || profitPercent < 0 || profitPercent > 500) {
            throw new IllegalArgumentException("Target keuntungan harus antara 0 sampai 500 persen.");
        }
        return calculateHpp() * (1 + profitPercent / 100.0);
    }

    /**
     * Menghasilkan teks ringkas untuk pilihan produk pada antarmuka.
     *
     * @return nama dan jumlah produksi
     */
    @Override
    public String toString() {
        return "ID " + id + " - " + name + " (" + productionQuantity + " unit)";
    }
}
