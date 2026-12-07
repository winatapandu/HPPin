package com.mycompany.hppin.model;

/**
 * Biaya bahan baku yang dihitung dari jumlah pemakaian dikali harga satuan.
 */
public class MaterialCost extends ProductionCost {
    private final double quantity;
    private final double unitPrice;

    /**
     * Membuat biaya bahan baku.
     *
     * @param name nama bahan
     * @param quantity jumlah pemakaian
     * @param unitPrice harga per satuan
     * @throws IllegalArgumentException jika jumlah atau harga tidak valid
     */
    public MaterialCost(String name, double quantity, double unitPrice) {
        super(name);
        if (!Double.isFinite(quantity) || quantity <= 0) {
            throw new IllegalArgumentException("Jumlah pemakaian harus lebih dari 0.");
        }
        if (!Double.isFinite(unitPrice) || unitPrice < 0) {
            throw new IllegalArgumentException("Harga satuan tidak boleh negatif.");
        }
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    /**
     * Menghitung biaya bahan baku.
     *
     * @return jumlah pemakaian dikali harga satuan
     */
    @Override
    public double calculate() {
        return quantity * unitPrice;
    }

    /**
     * Mengambil jenis biaya.
     *
     * @return label Bahan Baku
     */
    @Override
    public String getType() {
        return "Bahan Baku";
    }
}
