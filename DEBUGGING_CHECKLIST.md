# Checklist Debugging HPPin

Lakukan langkah berikut di NetBeans sebelum pengumpulan:

1. Jalankan `mvn clean test` dan pastikan semua unit test Passed.
2. Jalankan `mvn clean javafx:run`.
3. Uji tambah produk dengan data valid.
4. Uji nama produk kosong dan jumlah produksi berupa huruf.
5. Uji penambahan biaya untuk ketiga jenis biaya.
6. Uji biaya negatif dan jumlah pemakaian nol.
7. Uji perhitungan produk yang belum memiliki biaya.
8. Uji target keuntungan 0%, 30%, 500%, dan 501%.
9. Periksa hasil total biaya, HPP, harga jual, dan estimasi laba.
10. Periksa tab riwayat setelah perhitungan dilakukan.

## Penggunaan Debugger NetBeans
- Pasang breakpoint pada `HppController.calculate(...)` dan `Product.calculateHpp()`.
- Jalankan Debug Project.
- Masukkan data uji lalu perhatikan nilai `productId`, `profit`, `totalCost`, dan `hpp` pada Variables.
- Gunakan Step Into / Step Over untuk mengikuti alur Controller ke Model.
- Hapus breakpoint setelah pemeriksaan.

Catat tanggal, skenario, hasil aktual, dan status pengujian saat melakukan debugging.
