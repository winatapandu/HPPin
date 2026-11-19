/**
 * Subclass biaya tenaga kerja.
 */
public class BiayaTenagaKerja extends KomponenBiaya {
    private double jumlahJam;
    private double upahPerJam;

    public BiayaTenagaKerja(String keterangan, double jumlahJam, double upahPerJam) {
        super(keterangan);
        setJumlahJam(jumlahJam);
        setUpahPerJam(upahPerJam);
    }

    public double getJumlahJam() {
        return jumlahJam;
    }

    public void setJumlahJam(double jumlahJam) {
        if (jumlahJam <= 0) {
            throw new IllegalArgumentException("Jumlah jam harus lebih dari 0.");
        }
        this.jumlahJam = jumlahJam;
    }

    public double getUpahPerJam() {
        return upahPerJam;
    }

    public void setUpahPerJam(double upahPerJam) {
        if (upahPerJam < 0) {
            throw new IllegalArgumentException("Upah per jam tidak boleh negatif.");
        }
        this.upahPerJam = upahPerJam;
    }

    @Override
    public double hitungBiaya() {
        return jumlahJam * upahPerJam;
    }

    @Override
    public String getJenisBiaya() {
        return "Tenaga Kerja";
    }
}
