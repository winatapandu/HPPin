import java.util.ArrayList;
import java.util.List;

/**
 * Menyimpan informasi produk dan komponen biaya produksinya.
 */
public class Produk {
    private int id;
    private String nama;
    private int jumlahProduksi;
    private final List<KomponenBiaya> daftarBiaya;

    public Produk(int id, String nama, int jumlahProduksi) {
        setId(id);
        setNama(nama);
        setJumlahProduksi(jumlahProduksi);
        this.daftarBiaya = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID produk harus lebih dari 0.");
        }
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama produk tidak boleh kosong.");
        }
        this.nama = nama.trim();
    }

    public int getJumlahProduksi() {
        return jumlahProduksi;
    }

    public void setJumlahProduksi(int jumlahProduksi) {
        if (jumlahProduksi <= 0) {
            throw new IllegalArgumentException("Jumlah produksi harus lebih dari 0.");
        }
        this.jumlahProduksi = jumlahProduksi;
    }

    public List<KomponenBiaya> getDaftarBiaya() {
        return daftarBiaya;
    }

    public void tambahBiaya(KomponenBiaya biaya) {
        if (biaya != null) {
            daftarBiaya.add(biaya);
        }
    }

    public double hitungTotalBiaya() {
        double total = 0;
        for (KomponenBiaya biaya : daftarBiaya) {
            total += biaya.hitungBiaya();
        }
        return total;
    }

    public double hitungHPP() {
        return hitungTotalBiaya() / jumlahProduksi;
    }

    public double hitungHargaJual(double persentaseKeuntungan) {
        if (persentaseKeuntungan < 0) {
            throw new IllegalArgumentException("Persentase keuntungan tidak boleh negatif.");
        }
        return hitungHPP() * (1 + persentaseKeuntungan / 100.0);
    }

    /** Teks yang tampil pada ComboBox pilihan produk di GUI. */
    @Override
    public String toString() {
        return "ID " + id + " - " + nama + " (" + jumlahProduksi + " unit)";
    }
}
