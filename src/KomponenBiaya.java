/**
 * Superclass untuk seluruh jenis biaya produksi.
 * Menerapkan encapsulation melalui atribut private dan getter/setter.
 */
public abstract class KomponenBiaya {
    private String keterangan;

    public KomponenBiaya(String keterangan) {
        setKeterangan(keterangan);
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        if (keterangan == null || keterangan.trim().isEmpty()) {
            throw new IllegalArgumentException("Keterangan biaya tidak boleh kosong.");
        }
        this.keterangan = keterangan.trim();
    }

    public abstract double hitungBiaya();

    public abstract String getJenisBiaya();
}
