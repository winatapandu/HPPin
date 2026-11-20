# HPPin - Sistem Perhitungan Harga Pokok Produksi UMKM 

## Struktur folder
HPPin_Java/
├── pom.xml
├── src/
│   ├── Main.java                 
│   ├── HPPinApp.java             
│   ├── MainConsole.java          
│   ├── HPPinSystem.java          
│   ├── Produk.java
│   ├── KomponenBiaya.java
│   ├── BiayaBahanBaku.java
│   ├── BiayaTenagaKerja.java
│   ├── BiayaOperasional.java
│   └── RiwayatPerhitungan.java
└── README.md

## Alur penggunaan
1. Tab Produk: isi nama dan jumlah produksi, klik Tambah Produk.
2. Tab Biaya Produksi: pilih produk dan jenis biaya (bahan baku / tenaga kerja / operasional), isi form (label menyesuaikan jenis), klik Tambah Biaya.
3. Tab Hitung HPP: pilih produk, isi target keuntungan (%), klik Hitung.
4. Tab Riwayat: melihat semua perhitungan yang pernah dilakukan.

Angka desimal boleh memakai titik atau koma (`2.5` atau `2,5`). Jangan memakai
pemisah ribuan (tulis `2500`, bukan `2.500`).

## Rumus
- Total biaya produksi = total bahan baku + tenaga kerja + operasional
- HPP per unit = total biaya produksi / jumlah produk
- Harga jual = HPP x (1 + persentase keuntungan / 100)
- Estimasi total laba = (harga jual - HPP) x jumlah produk


