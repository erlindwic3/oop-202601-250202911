# Catatan Minggu 11: Persistensi Data, DAO dan JDBC

## Yang saya kerjakan
Saya mengimplementasikan `JdbcAsetDAO` dan `JdbcPeminjamanDAO` untuk
menyimpan dan membaca data di PostgreSQL 16 lewat JDBC. Semua query memakai
PreparedStatement, koneksi ditutup otomatis dengan try-with-resources, dan
SQLException dibungkus DataAksesException. Objek aset dibuat dari baris
database lewat AsetFactory. Semua tes minggu 1 sampai 11 lulus (69 tes),
termasuk 10 tes Minggu11DaoTest yang berjalan di database.

## Keputusan desain
Hierarki aset saya petakan ke satu tabel `aset` dengan kolom `jenis` sebagai
pembeda, dan kolom khusus jenis (kapasitas, spesifikasi, dan seterusnya)
berisi NULL untuk jenis lain. Data peminjam dimuat dengan JOIN, sedangkan
aset dimuat lewat AsetDAO.cariByKode. Status peminjaman dipulihkan dengan
setStatusDariPenyimpanan, bukan ubahStatus, supaya data dari database tidak
divalidasi ulang. Keputusan ini saya catat di docs/asumsi.md.

## Kendala
Saya menjalankan PostgreSQL langsung di laptop (bukan Docker). Perintah psql
sempat gagal karena folder bin PostgreSQL belum ada di PATH, dan satu perintah
terpotong sehingga nama berkas `sql/schema.sql` tidak ikut terketik. Saya
mengatasinya dengan memakai path lengkap psql.exe. Versi Java di terminal juga
masih 25, jadi saya mengarahkan JAVA_HOME ke JDK 21. Variabel DB_URL, DB_USER,
dan DB_PASSWORD harus diatur di terminal yang sama dengan yang menjalankan
tes, karena kalau tidak, tes database dilewati.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: penyusunan kode `JdbcAsetDAO` dan
  `JdbcPeminjamanDAO`, langkah instalasi dan konfigurasi PostgreSQL, serta
  cara mengatur variabel lingkungan.
- Prompt utama:
  1. "ini gimana urutan pengerjaannya gw pengen pake PostgreSQL aja"
  2. Saya menempelkan schema.sql, Koneksi, interface DAO, kerangka kelas,
     model Peminjaman dan Peminjam, serta Minggu11DaoTest agar kode
     disesuaikan dengan proyek saya.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: (isi sendiri, atau
  tulis "tidak ada" kalau memang tidak ada)
- Satu hal yang saya pahami lebih baik sekarang: PreparedStatement mengirim
  nilai sebagai parameter, bukan menggabungnya ke teks SQL, sehingga masukan
  seperti `X'; DROP TABLE aset;--` hanya tersimpan sebagai teks dan tidak
  dijalankan.