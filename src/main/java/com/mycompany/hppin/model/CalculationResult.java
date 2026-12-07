package com.mycompany.hppin.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Menyimpan hasil perhitungan HPP sebagai riwayat.
 */
public class CalculationResult {
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private final String productName;
    private final int quantity;
    private final double totalCost;
    private final double hpp;
    private final double profitPercent;
    private final double sellingPrice;
    private final LocalDateTime calculatedAt;

    /**
     * Membuat ringkasan hasil perhitungan dari produk.
     *
     * @param product produk yang dihitung
     * @param profitPercent persentase keuntungan
     */
    public CalculationResult(Product product, double profitPercent) {
        this.productName = product.getName();
        this.quantity = product.getProductionQuantity();
        this.totalCost = product.calculateTotalCost();
        this.hpp = product.calculateHpp();
        this.profitPercent = profitPercent;
        this.sellingPrice = product.calculateSellingPrice(profitPercent);
        this.calculatedAt = LocalDateTime.now();
    }

    /**
     * Mengambil nama produk.
     *
     * @return nama produk
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Mengambil jumlah produksi.
     *
     * @return jumlah produk
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Mengambil total biaya produksi.
     *
     * @return total biaya
     */
    public double getTotalCost() {
        return totalCost;
    }

    /**
     * Mengambil HPP per unit.
     *
     * @return HPP per unit
     */
    public double getHpp() {
        return hpp;
    }

    /**
     * Mengambil persentase keuntungan.
     *
     * @return persentase keuntungan
     */
    public double getProfitPercent() {
        return profitPercent;
    }

    /**
     * Mengambil rekomendasi harga jual per unit.
     *
     * @return harga jual per unit
     */
    public double getSellingPrice() {
        return sellingPrice;
    }

    /**
     * Menghasilkan ringkasan hasil yang mudah dibaca.
     *
     * @return ringkasan perhitungan
     */
    public String toDisplayText() {
        double profitPerUnit = sellingPrice - hpp;
        double totalProfit = profitPerUnit * quantity;
        return String.format(
                "Waktu perhitungan : %s%nProduk             : %s%nJumlah produksi    : %d unit%n"
                + "Total biaya        : Rp%,.2f%nHPP per unit       : Rp%,.2f%n"
                + "Target keuntungan : %.2f%%%nHarga jual per unit: Rp%,.2f%n"
                + "Estimasi laba total: Rp%,.2f",
                calculatedAt.format(DATE_FORMAT), productName, quantity, totalCost,
                hpp, profitPercent, sellingPrice, totalProfit);
    }
}
