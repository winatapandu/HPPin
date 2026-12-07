package com.mycompany.hppin.model;

/**
 * Kelas dasar untuk komponen biaya produksi.
 */
public abstract class ProductionCost {
    private final String description;

    /**
     * Membuat komponen biaya.
     *
     * @param description keterangan biaya
     * @throws IllegalArgumentException jika keterangan kosong
     */
    protected ProductionCost(String description) {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Keterangan biaya wajib diisi.");
        }
        this.description = description.trim();
    }

    /**
     * Mengambil keterangan biaya.
     *
     * @return keterangan biaya
     */
    public String getDescription() {
        return description;
    }

    /**
     * Menghitung nilai biaya sesuai jenis komponen.
     *
     * @return nilai biaya dalam rupiah
     */
    public abstract double calculate();

    /**
     * Mengambil nama jenis biaya.
     *
     * @return nama jenis biaya
     */
    public abstract String getType();
}
