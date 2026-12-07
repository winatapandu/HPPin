# HPPin – Sistem Perhitungan HPP dan Rekomendasi Harga Jual UMKM

HPPin adalah aplikasi desktop Java untuk membantu UMKM mencatat produk, memasukkan biaya bahan baku, tenaga kerja, dan operasional, menghitung Harga Pokok Produksi (HPP), serta memperoleh rekomendasi harga jual berdasarkan target keuntungan.

## Teknologi
- Java 17
- JavaFX 21 (antarmuka desktop)
- Maven (manajemen build dan dependensi)
- JUnit 5 (unit testing)

## Struktur MVC

```text
src/
├── main/java/com/mycompany/hppin/
│   ├── Main.java
│   ├── model/
│   │   ├── Product.java
│   │   ├── ProductionCost.java
│   │   ├── MaterialCost.java
│   │   ├── LaborCost.java
│   │   ├── OperationalCost.java
│   │   ├── CalculationResult.java
│   │   └── HppService.java
│   ├── view/
│   │   └── HppView.java
│   └── controller/
│       └── HppController.java
└── test/java/com/mycompany/hppin/
    ├── model/HppServiceTest.java
    └── controller/HppControllerTest.java
```

- **Model** (`model`): menyimpan data produk, jenis biaya, riwayat, validasi domain, dan rumus HPP.
- **View** (`view`): menampilkan JavaFX GUI dan mengirim event pengguna ke Controller. Tidak menyimpan rumus bisnis.
- **Controller** (`controller`): memvalidasi teks dari form dan menghubungkan View dengan Model.

## Fitur
1. Menambah dan melihat produk.
2. Menambahkan biaya bahan baku (jumlah × harga satuan).
3. Menambahkan biaya tenaga kerja (jam × upah per jam).
4. Menambahkan biaya operasional (nominal langsung).
5. Menghitung total biaya, HPP per unit, rekomendasi harga jual, dan estimasi laba.
6. Melihat riwayat perhitungan selama aplikasi berjalan.

## Rumus
- Total biaya produksi = bahan baku + tenaga kerja + operasional.
- HPP per unit = total biaya produksi ÷ jumlah produk.
- Harga jual = HPP × (1 + target keuntungan / 100).
- Estimasi laba total = (harga jual − HPP) × jumlah produksi.

## Persyaratan
- JDK 17 atau lebih baru.
- Maven 3.8 atau lebih baru.
- Koneksi internet saat pertama kali build agar Maven dapat mengunduh JavaFX dan JUnit.

Periksa instalasi:
```bash
java -version
mvn -version
```

## Cara menjalankan aplikasi

Buka terminal pada folder yang berisi `pom.xml`, lalu jalankan:
```bash
mvn clean javafx:run
```

Di NetBeans:
1. Pilih **File → Open Project**, lalu pilih folder `HPPin_UAP_MVC`.
2. Tunggu Maven menyelesaikan pengunduhan dependensi.
3. Klik kanan project, pilih **Clean and Build**.
4. Jalankan goal Maven `javafx:run` atau jalankan `Main` dengan konfigurasi Maven yang sesuai.

## Cara menjalankan unit test

```bash
mvn test
```

Hasil yang diharapkan: seluruh 10 unit test berstatus **Passed**. Ringkasan hasil dapat dilihat pada `target/surefire-reports`.

## Contoh penggunaan

1. Tab **Produk**: masukkan nama produk `Kue Cokelat` dan jumlah produksi `20`.
2. Tab **Biaya Produksi**: pilih produk, jenis biaya, keterangan, dan angka biaya.
   - Bahan baku: jumlah pemakaian dan harga per satuan.
   - Tenaga kerja: jumlah jam kerja dan upah per jam.
   - Operasional: nominal biaya langsung.
3. Tab **Hitung HPP**: pilih produk dan masukkan target keuntungan, misalnya `30`.
4. Tab **Riwayat**: hasil perhitungan yang sudah dilakukan akan ditampilkan.

Angka desimal dapat menggunakan titik atau koma. Jangan masukkan pemisah ribuan pada kolom angka.

## Validasi dan penanganan error
- Nama/keterangan wajib diisi.
- Jumlah produksi dan jumlah pemakaian harus lebih dari nol.
- Biaya tidak boleh negatif.
- Target keuntungan harus berada pada rentang 0–500%.
- Kesalahan input ditampilkan melalui dialog peringatan; kesalahan runtime yang tidak terduga ditangani agar aplikasi tidak langsung berhenti.

## Materi PBO
- Encapsulation: atribut model dibuat `private` dan data diberikan melalui method yang terkontrol.
- Inheritance: `MaterialCost`, `LaborCost`, dan `OperationalCost` mewarisi `ProductionCost`.
- Polymorphism: method `calculate()` dipanggil melalui tipe induk `ProductionCost`.
- Class dan Object: `Product`, komponen biaya, service, controller, dan view dibuat sebagai class terpisah.
- Control flow dan validasi: digunakan dalam Controller dan Model.

## Catatan penyimpanan
Data produk dan riwayat disimpan di memori selama aplikasi berjalan. Data akan kembali kosong setelah aplikasi ditutup. Versi ini sengaja dibuat sederhana dan belum memakai database.
