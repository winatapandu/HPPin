# Catatan Code Review Internal HPPin

Checklist review untuk diperiksa sebelum pengumpulan:

- [x] Nama class, method, dan variabel menggambarkan fungsinya.
- [x] Rumus bisnis berada di Model, bukan di View.
- [x] View hanya menangani komponen JavaFX dan event pengguna.
- [x] Controller menjadi penghubung View dan Model.
- [x] Konstanta ukuran jendela menggunakan konstanta bernama.
- [x] Komponen biaya menggunakan satu superclass sehingga perhitungan biaya tidak diduplikasi.
- [x] Daftar produk dan riwayat yang diberikan Model bersifat read-only.
- [x] Validasi angka dan rentang dilakukan sebelum perhitungan.
- [x] Tidak ada class console lama yang tidak diperlukan dalam source final.
- [x] Unit test tersedia untuk skenario normal, batas, dan exception.

Catatan: checklist ini adalah panduan review kode. Mahasiswa tetap perlu melakukan pemeriksaan manual dan mencatat hasil review sesuai proses praktikum.
