/**
 * Subclass biaya bahan baku.
 * Biaya dihitung dari jumlah pemakaian dikali harga satuan.
 */
public class BiayaBahanBaku extends KomponenBiaya {
    private double jumlahPemakaian;
    private double hargaSatuan;

    public BiayaBahanBaku(String namaBahan, double jumlahPemakaian, double hargaSatuan) {
        super(namaBahan);
        setJumlahPemakaian(jumlahPemakaian);
        setHargaSatuan(hargaSatuan);
    }

    public double getJumlahPemakaian() {
        return jumlahPemakaian;
    }

    public void setJumlahPemakaian(double jumlahPemakaian) {
        if (jumlahPemakaian <= 0) {
            throw new IllegalArgumentException("Jumlah pemakaian harus lebih dari 0.");
        }
        this.jumlahPemakaian = jumlahPemakaian;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(double hargaSatuan) {
        if (hargaSatuan < 0) {
            throw new IllegalArgumentException("Harga satuan tidak boleh negatif.");
        }
        this.hargaSatuan = hargaSatuan;
    }

    @Override
    public double hitungBiaya() {
        return jumlahPemakaian * hargaSatuan;
    }

    @Override
    public String getJenisBiaya() {
        return "Bahan Baku";
    }
}
