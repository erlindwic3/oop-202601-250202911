# Catatan Minggu 07: Koleksi

## Yang Saya Kerjakan

Saya mengimplementasikan 4 method pada kelas `JadwalPeminjaman`, yaitu `bentrok` untuk mengecek jadwal yang bertabrakan, `semuaUrutMulai` untuk mengurutkan jadwal berdasarkan waktu mulai, `perAset` untuk mengelompokkan peminjaman berdasarkan kode aset, dan `hapus` untuk menghapus data berdasarkan ID.

Saya juga membuat tes tambahan sendiri untuk menguji batas waktu. Semua 8 tes resmi dan tes tambahan berhasil dijalankan menggunakan perintah `.\scripts\uji.ps1 -Minggu 7`.

## Keputusan Desain

Saya menggunakan aturan bahwa dua peminjaman tidak dianggap bentrok jika waktu selesai peminjaman pertama sama dengan waktu mulai peminjaman berikutnya. Dengan begitu, aset bisa langsung digunakan oleh peminjam berikutnya tanpa dianggap bertabrakan.

## Kendala

Kesulitan saya adalah menentukan rumus untuk mengecek jadwal yang bertabrakan. Saya mengatasinya dengan menggunakan rumus overlap interval dan mencoba beberapa kondisi melalui tes tambahan sampai hasilnya sesuai.

## Penggunaan AI

- **Alat yang digunakan:** Claude (Anthropic).
- **Bagian yang dibantu:** Memahami instruksi tugas, membantu implementasi 4 method pada `JadwalPeminjaman`, dan memberikan contoh tes tambahan.
- **Cara menggunakan AI:** Saya memberikan instruksi tugas dan kode program yang berkaitan, kemudian meminta bantuan untuk memahami dan menyelesaikan bagian yang belum saya pahami.
- **Hasil penggunaan AI:** Saya menggunakan saran AI sebagai panduan, lalu menyesuaikannya dengan kode yang sudah ada. Saya juga menjalankan tes sendiri untuk memastikan program berjalan dengan benar.
- **Hal yang saya pelajari:** Saya lebih memahami cara mengurutkan data, mengelompokkan peminjaman, menghapus data, dan mengecek jadwal yang bertabrakan menggunakan Java.