package com.mycompany.hppin.model;

/**
 * Biaya operasional dengan nominal langsung.
 */
public class OperationalCost extends ProductionCost {
    private final double amount;

    /**
     * Membuat biaya operasional.
     *
     * @param description keterangan biaya
     * @param amount nominal biaya
     * @throws IllegalArgumentException jika nominal negatif atau tidak terbatas
     */
    public OperationalCost(String description, double amount) {
        super(description);
        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException("Nominal biaya tidak boleh negatif.");
        }
        this.amount = amount;
    }

    /**
     * Menghitung biaya operasional.
     *
     * @return nominal biaya
     */
    @Override
    public double calculate() {
        return amount;
    }

    /**
     * Mengambil jenis biaya.
     *
     * @return label Operasional
     */
    @Override
    public String getType() {
        return "Operasional";
    }
}
