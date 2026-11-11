import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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

    public void tampilkan() {
        System.out.println("----------------------------------------");
        System.out.println("Waktu             : " + waktu);
        System.out.println("Nama Produk       : " + namaProduk);
        System.out.printf("Total Biaya       : Rp%,.2f%n", totalBiaya);
        System.out.println("Jumlah Produksi   : " + jumlahProduksi);
        System.out.printf("HPP per Unit      : Rp%,.2f%n", hpp);
        System.out.printf("Target Keuntungan : %.2f%%%n", persentaseKeuntungan);
        System.out.printf("Rekomendasi Jual  : Rp%,.2f%n", hargaJual);
    }
}
