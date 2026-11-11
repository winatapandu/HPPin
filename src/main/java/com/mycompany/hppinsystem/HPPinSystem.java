import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Mengatur menu dan proses utama sistem HPPin.
 */
public class HPPinSystem {
    private final Scanner input;
    private final List<Produk> daftarProduk;
    private final List<RiwayatPerhitungan> riwayat;
    private int nomorProduk;

    public HPPinSystem(Scanner input) {
        this.input = input;
        this.daftarProduk = new ArrayList<>();
        this.riwayat = new ArrayList<>();
        this.nomorProduk = 1;
    }

    public void jalankan() {
        int pilihan;
        do {
            tampilkanMenu();
            pilihan = bacaInt("Pilih menu: ");

            switch (pilihan) {
                case 1:
                    tambahProduk();
                    break;
                case 2:
                    tampilkanProduk();
                    break;
                case 3:
                    tambahBiaya();
                    break;
                case 4:
                    hitungHPP();
                    break;
                case 5:
                    tampilkanRiwayat();
                    break;
                case 0:
                    System.out.println("\\nTerima kasih telah menggunakan HPPin.");
                    break;
                default:
                    System.out.println("Pilihan tidak tersedia. Silakan pilih kembali.");
            }
        } while (pilihan != 0);
    }

    private void tampilkanMenu() {
        System.out.println("\\n========================================");
        System.out.println("             SISTEM HPPin");
        System.out.println(" Perhitungan HPP dan Rekomendasi Harga");
        System.out.println("========================================");
        System.out.println("1. Tambah produk");
        System.out.println("2. Lihat daftar produk");
        System.out.println("3. Tambah biaya produksi");
        System.out.println("4. Hitung HPP dan harga jual");
        System.out.println("5. Lihat riwayat perhitungan");
        System.out.println("0. Keluar");
        System.out.println("----------------------------------------");
    }

    private void tambahProduk() {
        System.out.println("\\n--- TAMBAH PRODUK ---");
        String nama = bacaTeks("Nama produk: ");
        int jumlah = bacaIntPositif("Jumlah produk yang dihasilkan: ");

        try {
            Produk produk = new Produk(nomorProduk++, nama, jumlah);
            daftarProduk.add(produk);
            System.out.println("Produk berhasil ditambahkan.");
        } catch (IllegalArgumentException e) {
            System.out.println("Gagal menambahkan produk: " + e.getMessage());
        }
    }

    private void tampilkanProduk() {
        System.out.println("\\n--- DAFTAR PRODUK ---");
        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada produk. Tambahkan produk terlebih dahulu.");
            return;
        }

        for (Produk produk : daftarProduk) {
            System.out.println("ID: " + produk.getId()
                    + " | Nama: " + produk.getNama()
                    + " | Jumlah produksi: " + produk.getJumlahProduksi()
                    + " | Komponen biaya: " + produk.getDaftarBiaya().size());
        }
    }

    private void tambahBiaya() {
        System.out.println("\\n--- TAMBAH BIAYA PRODUKSI ---");
        Produk produk = pilihProduk();
        if (produk == null) {
            return;
        }

        System.out.println("Jenis biaya:");
        System.out.println("1. Bahan baku");
        System.out.println("2. Tenaga kerja");
        System.out.println("3. Operasional");
        int jenis = bacaInt("Pilih jenis biaya: ");

        try {
            switch (jenis) {
                case 1: {
                    String namaBahan = bacaTeks("Nama bahan: ");
                    double jumlah = bacaDoublePositif("Jumlah pemakaian: ");
                    double harga = bacaDoubleNonNegatif("Harga per satuan (Rp): ");
                    produk.tambahBiaya(new BiayaBahanBaku(namaBahan, jumlah, harga));
                    System.out.println("Biaya bahan baku berhasil ditambahkan.");
                    break;
                }
                case 2: {
                    String keterangan = bacaTeks("Keterangan tenaga kerja: ");
                    double jam = bacaDoublePositif("Jumlah jam kerja: ");
                    double upah = bacaDoubleNonNegatif("Upah per jam (Rp): ");
                    produk.tambahBiaya(new BiayaTenagaKerja(keterangan, jam, upah));
                    System.out.println("Biaya tenaga kerja berhasil ditambahkan.");
                    break;
                }
                case 3: {
                    String keterangan = bacaTeks("Keterangan operasional: ");
                    double nominal = bacaDoubleNonNegatif("Nominal biaya (Rp): ");
                    produk.tambahBiaya(new BiayaOperasional(keterangan, nominal));
                    System.out.println("Biaya operasional berhasil ditambahkan.");
                    break;
                }
                default:
                    System.out.println("Jenis biaya tidak tersedia.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Data biaya tidak valid: " + e.getMessage());
        }
    }

    private void hitungHPP() {
        System.out.println("\\n--- PERHITUNGAN HPP ---");
        Produk produk = pilihProduk();
        if (produk == null) {
            return;
        }

        if (produk.getDaftarBiaya().isEmpty()) {
            System.out.println("Produk belum memiliki biaya produksi. Tambahkan biaya terlebih dahulu.");
            return;
        }

        double target = bacaDoubleNonNegatif("Target keuntungan (%): ");
        double total = produk.hitungTotalBiaya();
        double hpp = produk.hitungHPP();
        double hargaJual = produk.hitungHargaJual(target);
        double keuntunganPerUnit = hargaJual - hpp;

        System.out.println("\\n========== HASIL PERHITUNGAN ==========");
        System.out.println("Produk              : " + produk.getNama());
        System.out.println("Jumlah produksi     : " + produk.getJumlahProduksi());
        System.out.println("----------------------------------------");
        for (KomponenBiaya biaya : produk.getDaftarBiaya()) {
            System.out.printf("%-18s %-18s Rp%,.2f%n",
                    biaya.getJenisBiaya(), biaya.getKeterangan(), biaya.hitungBiaya());
        }
        System.out.println("----------------------------------------");
        System.out.printf("Total biaya produksi: Rp%,.2f%n", total);
        System.out.printf("HPP per unit        : Rp%,.2f%n", hpp);
        System.out.printf("Target keuntungan   : %.2f%%%n", target);
        System.out.printf("Rekomendasi harga   : Rp%,.2f%n", hargaJual);
        System.out.printf("Keuntungan per unit : Rp%,.2f%n", keuntunganPerUnit);
        System.out.printf("Estimasi total laba : Rp%,.2f%n", keuntunganPerUnit * produk.getJumlahProduksi());
        System.out.println("========================================");

        riwayat.add(new RiwayatPerhitungan(produk, target));
    }

    private void tampilkanRiwayat() {
        System.out.println("\\n--- RIWAYAT PERHITUNGAN ---");
        if (riwayat.isEmpty()) {
            System.out.println("Belum ada riwayat perhitungan.");
            return;
        }
        for (int i = 0; i < riwayat.size(); i++) {
            System.out.println("Riwayat ke-" + (i + 1));
            riwayat.get(i).tampilkan();
        }
    }

    private Produk pilihProduk() {
        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada produk. Tambahkan produk terlebih dahulu.");
            return null;
        }

        tampilkanProduk();
        int id = bacaInt("Masukkan ID produk: ");
        for (Produk produk : daftarProduk) {
            if (produk.getId() == id) {
                return produk;
            }
        }
        System.out.println("Produk dengan ID tersebut tidak ditemukan.");
        return null;
    }

    private String bacaTeks(String pesan) {
        while (true) {
            System.out.print(pesan);
            String nilai = input.nextLine().trim();
            if (!nilai.isEmpty()) {
                return nilai;
            }
            System.out.println("Input tidak boleh kosong.");
        }
    }

    private int bacaInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            String nilai = input.nextLine().trim();
            try {
                return Integer.parseInt(nilai);
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka bulat yang valid.");
            }
        }
    }

    private int bacaIntPositif(String pesan) {
        while (true) {
            int nilai = bacaInt(pesan);
            if (nilai > 0) {
                return nilai;
            }
            System.out.println("Nilai harus lebih dari 0.");
        }
    }

    private double bacaDoubleNonNegatif(String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim().replace(",", ".");
            try {
                double nilai = Double.parseDouble(teks);
                if (Double.isFinite(nilai) && nilai >= 0) {
                    return nilai;
                }
            } catch (NumberFormatException ignored) {
                // Tampilkan pesan validasi di bawah.
            }
            System.out.println("Masukkan angka yang valid dan tidak boleh negatif.");
        }
    }

    private double bacaDoublePositif(String pesan) {
        while (true) {
            double nilai = bacaDoubleNonNegatif(pesan);
            if (nilai > 0) {
                return nilai;
            }
            System.out.println("Nilai harus lebih dari 0.");
        }
    }
}
