# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan

Saya mengimplementasikan exception handling di tiga file: mengubah konstruktor `PeminjamanBentrokException`, `KuotaHabisException`, dan `StatusTidakSahException` agar pesannya jelas dan menyebut informasi yang relevan (kode aset, id peminjam, kuota, status asal dan tujuan). Saya juga mengimplementasikan `ubahStatus` di `Peminjaman.java` yang memvalidasi perpindahan status sesuai `docs/aturan-bisnis.md`,
dan `ajukan` di `JadwalPeminjaman.java` yang memeriksa bentrok dan kuota laptop sebelum menambahkan peminjaman. Semua 9 tes di `Minggu09ExceptionTest` lolos.

## Keputusan desain

Untuk `ubahStatus`, perpindahan status yang sah mengikuti persis tabel di `docs/aturan-bisnis.md` — diimplementasikan dengan `switch` expression satu barisper status asal. Status akhir (`DITOLAK`, `DIBATALKAN`, `DIKEMBALIKAN`) selalu mengembalikan `false` sehingga selalu melempar `StatusTidakSahException`. Pesan exception menyebut status asal dan tujuan, misalnya "Perpindahan status tidak sahdari DIAJUKAN ke DIPINJAM".

Untuk `ajukan`, saya memutuskan bahwa peminjaman berstatus `DITOLAK` atau `DIBATALKAN` tidak lagi menempati jadwal (tidak ikut dicek saat deteksi bentrok), dan status `DIAJUKAN` tidak dihitung dalam kuota laptop — hanya `DISETUJUI` dan `DIPINJAM` yang dihitung. Kedua keputusan ini sudah dicatat di `docs/asumsi.md` (A-07) dan akan dibuktikan dengan tes di `mahasiswa/KeputusanMinggu09Test.java`.

## Kendala

Kendala terbesar adalah error `Duplicate method bentrok` dan `Syntax error insert } to complete ClassBody` yang muncul karena saat menambahkan kode baru, method lama tidak dihapus dan ada teks yang tidak sengaja ikut tersimpan di akhir file. Saya mengatasinya dengan membaca pesan error dengan teliti — error selalu menyebut nomorbaris yang bermasalah — lalu memeriksa isi file yang bersangkutan dan menghapusduplikat atau karakter sisa.

## Penggunaan AI

* Alat yang dipakai: Claude (Anthropic)
* Bagian yang dibantu AI: `PeminjamanBentrokException`, `KuotaHabisException`,
  `StatusTidakSahException` (konstruktor), `Peminjaman.ubahStatus`,
  `JadwalPeminjaman.bentrok` (diperbarui), `JadwalPeminjaman.ajukan`,
  dan `docs/asumsi.md`.
* Prompt utama:
  1. "APA SAJA YANG PERLU DIKERJAKAN" (dengan link `docs/minggu-09.md`)
  2. Menempelkan isi file stub exception, `StatusPeminjaman.java`, `Peminjaman.java`,
     `Aset.java`, `JenisAset.java`, `Peminjam.java`, dan `docs/aturan-bisnis.md`,
     lalu meminta implementasi lengkap.
  3. Menempelkan output error Maven dan meminta diagnosis serta perbaikan.
* Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya menerima semua
  keputusan desain yang disarankan AI (half-open interval, DITOLAK/DIBATALKAN tidak
  menempati jadwal, DIAJUKAN tidak dihitung kuota) karena semuanya konsisten dengan
  aturan di `docs/aturan-bisnis.md` dan lolos tes resmi. Saya tetap menjalankan
  sendiri setiap tes sebelum commit untuk memverifikasi.
* Satu hal yang saya pahami lebih baik sekarang: Kenapa `switch` expression di Java
  bisa dipakai untuk mengembalikan nilai boolean — setiap `case` mengembalikan
  `true` atau `false` langsung, sehingga logika perpindahan status bisa ditulis
  ringkas dan mudah dibaca dibandingkan banyak `if-else` berantai.