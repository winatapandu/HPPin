# HPPin - Sistem Perhitungan Harga Pokok Produksi UMKM (Versi GUI JavaFX)

HPPin membantu UMKM mencatat produk, biaya produksi, menghitung HPP, dan
menyimulasikan harga jual. Versi ini sudah dilengkapi **antarmuka grafis (GUI) JavaFX**.
Versi console dari tugas sebelumnya tetap disertakan (`MainConsole`).

## Kebutuhan
- JDK 17 atau lebih baru
- JavaFX SDK 17+ (https://gluonhq.com/products/javafx/) **atau** Maven (JavaFX diunduh otomatis)

## Struktur folder
```text
HPPin_Java/
├── pom.xml
├── src/
│   ├── Main.java                 <- peluncur aplikasi GUI
│   ├── HPPinApp.java             <- BARU: seluruh tampilan JavaFX + event handling + validasi
│   ├── MainConsole.java          <- versi console (dulu Main.java)
│   ├── HPPinSystem.java          <- logika menu console
│   ├── Produk.java
│   ├── KomponenBiaya.java
│   ├── BiayaBahanBaku.java
│   ├── BiayaTenagaKerja.java
│   ├── BiayaOperasional.java
│   └── RiwayatPerhitungan.java
└── README.md
```

## Cara menjalankan GUI

### Opsi A - Maven (paling mudah)
```bash
mvn javafx:run
```

### Opsi B - Terminal dengan JavaFX SDK
Ganti `PATH_FX` dengan folder `lib` pada JavaFX SDK yang sudah diunduh.
```bash
javac --module-path PATH_FX --add-modules javafx.controls -d out src/*.java
java  --module-path PATH_FX --add-modules javafx.controls -cp out Main
```

### Opsi C - IntelliJ IDEA / NetBeans / Eclipse
1. Tambahkan library JavaFX SDK ke project.
2. Tambahkan VM options: `--module-path PATH_FX --add-modules javafx.controls`
3. Jalankan class `Main`.

## Cara menjalankan versi console (tanpa JavaFX)
```bash
javac -d out src/Produk.java src/KomponenBiaya.java src/Biaya*.java src/RiwayatPerhitungan.java src/HPPinSystem.java src/MainConsole.java
java -cp out MainConsole
```

## Pemenuhan tahap tugas

| Tahap | Implementasi di `HPPinApp.java` |
|-------|---------------------------------|
| 1. Desain GUI | Jendela `Stage` + `Scene`; layout `VBox`, `HBox`, `GridPane`; form input dengan `Label`, `TextField`, `Button` (ditambah `ComboBox`, `TextArea`, `TabPane`). |
| 2. Event Handling Dasar | Semua tombol memakai `setOnAction(...)`; saat diklik, teks diambil dengan `getText()` lalu diproses menjadi objek `Produk` / `KomponenBiaya`. |
| 3. Validasi & Alert | `Alert` WARNING bila kolom kosong atau produk belum dipilih; `try-catch` `NumberFormatException` + `IllegalArgumentException` yang menampilkan `Alert` ERROR; `Alert` INFORMATION saat berhasil. |

## Alur penggunaan
1. Tab **Produk**: isi nama dan jumlah produksi, klik *Tambah Produk*.
2. Tab **Biaya Produksi**: pilih produk dan jenis biaya (bahan baku / tenaga kerja / operasional), isi form (label menyesuaikan jenis), klik *Tambah Biaya*.
3. Tab **Hitung HPP**: pilih produk, isi target keuntungan (%), klik *Hitung*.
4. Tab **Riwayat**: melihat semua perhitungan yang pernah dilakukan.

Angka desimal boleh memakai titik atau koma (`2.5` atau `2,5`). Jangan memakai
pemisah ribuan (tulis `2500`, bukan `2.500`).

## Rumus
- Total biaya produksi = total bahan baku + tenaga kerja + operasional
- HPP per unit = total biaya produksi / jumlah produk
- Harga jual = HPP x (1 + persentase keuntungan / 100)
- Estimasi total laba = (harga jual - HPP) x jumlah produk

## Materi PBO yang diterapkan
Encapsulation (atribut `private` + getter/setter), Inheritance (`BiayaBahanBaku`,
`BiayaTenagaKerja`, `BiayaOperasional` mewarisi `KomponenBiaya`), dan Polymorphism
(`hitungBiaya()` dipanggil lewat referensi `KomponenBiaya`) tetap dipakai oleh GUI.

## Catatan
Data disimpan selama aplikasi berjalan; setelah ditutup data kembali kosong.
/target/
