package com.mycompany.hppin.model;

/**
 * Biaya tenaga kerja yang dihitung dari jam kerja dikali upah per jam.
 */
public class LaborCost extends ProductionCost {
    private final double hours;
    private final double hourlyRate;

    /**
     * Membuat biaya tenaga kerja.
     *
     * @param description keterangan pekerjaan
     * @param hours jumlah jam kerja
     * @param hourlyRate upah per jam
     * @throws IllegalArgumentException jika jam atau upah tidak valid
     */
    public LaborCost(String description, double hours, double hourlyRate) {
        super(description);
        if (!Double.isFinite(hours) || hours <= 0) {
            throw new IllegalArgumentException("Jumlah jam kerja harus lebih dari 0.");
        }
        if (!Double.isFinite(hourlyRate) || hourlyRate < 0) {
            throw new IllegalArgumentException("Upah per jam tidak boleh negatif.");
        }
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    /**
     * Menghitung biaya tenaga kerja.
     *
     * @return jam kerja dikali upah per jam
     */
    @Override
    public double calculate() {
        return hours * hourlyRate;
    }

    /**
     * Mengambil jenis biaya.
     *
     * @return label Tenaga Kerja
     */
    @Override
    public String getType() {
        return "Tenaga Kerja";
    }
}
