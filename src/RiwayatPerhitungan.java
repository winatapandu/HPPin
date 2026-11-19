import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Menyimpan ringkasan hasil perhitungan HPP.
 */
public class RiwayatPerhitungan {
    private final String namaProduk;
    private final double totalBiaya;
    private final int jumlahProduksi;
    private final double hpp;
    private final double persentaseKeuntungan;
    private final double hargaJual;
    private final String waktu;

    public RiwayatPerhitungan(Produk produk, double persentaseKeuntungan) {
        this.namaProduk = produk.getNama();
        this.totalBiaya = produk.hitungTotalBiaya();
        this.jumlahProduksi = produk.getJumlahProduksi();
        this.hpp = produk.hitungHPP();
        this.persentaseKeuntungan = persentaseKeuntungan;
        this.hargaJual = produk.hitungHargaJual(persentaseKeuntungan);
        this.waktu = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
    }

    /** Ringkasan riwayat dalam bentuk teks (dipakai GUI maupun console). */
    public String getRingkasan() {
        Locale id = Locale.forLanguageTag("id-ID");
        StringBuilder sb = new StringBuilder();
        sb.append("----------------------------------------\n");
        sb.append("Waktu             : ").append(waktu).append("\n");
        sb.append("Nama Produk       : ").append(namaProduk).append("\n");
        sb.append(String.format(id, "Total Biaya       : Rp%,.2f%n", totalBiaya));
        sb.append("Jumlah Produksi   : ").append(jumlahProduksi).append("\n");
        sb.append(String.format(id, "HPP per Unit      : Rp%,.2f%n", hpp));
        sb.append(String.format(id, "Target Keuntungan : %.2f%%%n", persentaseKeuntungan));
        sb.append(String.format(id, "Rekomendasi Jual  : Rp%,.2f%n", hargaJual));
        return sb.toString();
    }

    public void tampilkan() {
        System.out.print(getRingkasan());
    }
}
