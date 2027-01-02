# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: TIDAK bentrok.
- Alasan: Rentang waktu diperlakukan sebagai interval half-open [mulai, selesai).
  Begitu satu peminjaman selesai pada suatu waktu, aset langsung bisa dipakai lagi
  mulai waktu itu juga — sesuai praktik umum sistem booking ruangan/aset.
- Dampak ke kode: JadwalPeminjaman.bentrok() — kondisi tumpang tindih memakai
  isBefore (strict), sehingga selesai == mulai menghasilkan false.
- Tes yang membuktikan: BatasBentrokTest.selesaiSamaDenganMulaiTidakDianggapBentrok

## A-02: denda terlambat kurang dari sehari atau lebih dari sehari
- Pertanyaan: Bagaimana denda dihitung bila terlambat 1 menit atau 25 jam?
- Keputusan: Pembulatan ke atas — 1 menit dihitung 1 hari, 25 jam dihitung 2 hari.
- Alasan: Sistem hanya mengenal hari bulat pada hitungDenda. Pembulatan ke atas
  lebih aman dari sisi pengelola aset dan mencegah celah "terlambat sebentar gratis".
- Dampak ke kode: implementasi hitungDenda di subkelas Aset (minggu selanjutnya).
- Tes yang membuktikan: (belum diimplementasikan, akan ditambahkan saat minggu denda)

## A-03: peminjam sama meminjam aset sama dua kali sehari
- Pertanyaan: Bolehkah satu peminjam meminjam aset yang sama dua kali pada hari yang sama?
- Keputusan: Boleh, selama rentang waktunya tidak tumpang tindih.
- Alasan: Aturan bentrok hanya berdasarkan overlap waktu, bukan identitas peminjam
  atau tanggal. Tidak ada larangan eksplisit di aturan-bisnis.md.
- Dampak ke kode: JadwalPeminjaman.bentrok() — tidak ada pengecekan tambahan
  berdasarkan tanggal atau identitas peminjam.
- Tes yang membuktikan: (tidak dibuatkan tes khusus karena ini konsekuensi alami
  dari implementasi bentrok yang sudah ada)

## A-04: tanggung jawab bila aset rusak tanpa saksi
- Pertanyaan: Siapa menanggung biaya bila kondisi aset saat kembali lebih buruk
  dan tidak ada saksi?
- Keputusan: Di luar cakupan implementasi kode saat ini — diserahkan ke kebijakan
  operasional pengelola.
- Alasan: Tidak ada aktor atau alur bisnis yang menangani sengketa kondisi aset
  di FR yang ada. Sistem hanya mencatat kondisi, bukan memutuskan tanggung jawab.
- Dampak ke kode: Tidak ada.
- Tes yang membuktikan: Tidak ada.

## A-05: pengajuan disetujui tapi aset rusak sebelum serah terima
- Pertanyaan: Apa yang terjadi pada pengajuan yang sudah disetujui bila aset
  dinyatakan rusak sebelum serah terima?
- Keputusan: Di luar cakupan implementasi kode saat ini. Petugas dapat membatalkan
  peminjaman (DISETUJUI → DIBATALKAN) secara manual.
- Alasan: Alur DISETUJUI → DIBATALKAN sudah tersedia di aturan perpindahan status.
  Tidak ada FR yang mengotomasi pembatalan saat aset rusak.
- Dampak ke kode: Peminjaman.ubahStatus() — DISETUJUI ke DIBATALKAN sudah sah.
- Tes yang membuktikan: (tercakup di tes perpindahan status sah)

## A-06: pembatalan mendadak dan DIAJUKAN langsung DIBATALKAN
- Pertanyaan: Apakah pembatalan mendadak dikenai sanksi? Bolehkah DIAJUKAN
  langsung DIBATALKAN?
- Keputusan: Tidak ada sanksi pembatalan dalam implementasi ini. DIAJUKAN langsung
  DIBATALKAN TIDAK diizinkan — harus lewat DISETUJUI dulu.
- Alasan: Tidak ada aturan sanksi eksplisit di aturan-bisnis.md. Perpindahan
  DIAJUKAN → DIBATALKAN tidak ada di daftar perpindahan sah, jadi melempar
  StatusTidakSahException.
- Dampak ke kode: Peminjaman.ubahStatus() — switch case DIAJUKAN hanya mengizinkan
  DISETUJUI atau DITOLAK.
- Tes yang membuktikan: (tercakup di tes perpindahan tidak sah)

## A-07: DITOLAK/DIBATALKAN menempati jadwal, DIAJUKAN dalam kuota
- Pertanyaan: Apakah DITOLAK/DIBATALKAN masih menempati jadwal? Apakah DIAJUKAN
  dihitung dalam kuota?
- Keputusan: DITOLAK dan DIBATALKAN TIDAK menempati jadwal. DIAJUKAN TIDAK
  dihitung dalam kuota laptop.
- Alasan: Peminjaman yang ditolak/dibatalkan tidak akan terjadi, slot waktunya
  harus bebas. Kuota sudah ditetapkan eksplisit di aturan-bisnis.md poin 5:
  hanya DISETUJUI dan DIPINJAM yang dihitung.
- Dampak ke kode: JadwalPeminjaman.bentrok() — skip DITOLAK/DIBATALKAN.
  JadwalPeminjaman.ajukan() — cek kuota hanya untuk DISETUJUI/DIPINJAM.
- Tes yang membuktikan: KeputusanMinggu09Test

## A-08: pemetaan hierarki aset ke tabel database
- Pertanyaan: bagaimana memetakan Ruang, Laptop, dan AlatLab ke database?
- Keputusan: satu tabel `aset` dengan kolom `jenis` sebagai pembeda; kolom khusus jenis (kapasitas, spesifikasi, nomor_inventaris, laboratorium, tingkat_risiko) boleh NULL
- Alasan: skema bawaan sudah demikian, query lebih sederhana, dan tidak butuh JOIN saat membaca aset
- Dampak ke kode: JdbcAsetDAO.simpan mengisi kolom sesuai jenis (setNull untuk kolom jenis lain), dan JdbcAsetDAO.petakan membuat objek lewat AsetFactory lalu memulihkan status dan kondisi
- Tes yang membuktikan: Minggu11DaoTest.simpanLaluCariRuang, Minggu11DaoTest.simpanLaluCariLaptop

## A-09: cara membaca peminjam saat memuat peminjaman
- Pertanyaan: data peminjam dimuat dengan JOIN atau query terpisah?
- Keputusan: memakai JOIN antara tabel peminjaman dan peminjam dalam satu query, sedangkan aset dimuat lewat AsetDAO.cariByKode
- Alasan: data peminjam ikut terbaca dalam satu kali akses ke database, dan pembuatan objek aset tetap lewat AsetFactory di satu tempat
- Dampak ke kode: JdbcPeminjamanDAO.cariById; status dipulihkan dengan setStatusDariPenyimpanan, bukan ubahStatus
- Tes yang membuktikan: Minggu11DaoTest.peminjamanDisimpanDanDibacaKembali

## A-10: atribut kosong pada pembuatan aset lewat API
- Pertanyaan: bagaimana AsetRequest dipetakan ke AsetFactory bila atribut yang dibutuhkan jenis tertentu bernilai null?
- Keputusan: atribut wajib per jenis (RUANG: kapasitas; LAPTOP: spesifikasi dan nomorInventaris; ALAT_LAB: laboratorium dan tingkatRisiko) diperiksa di AsetService. Atribut yang kosong melempar IllegalArgumentException, yang dipetakan menjadi HTTP 400
- Alasan: data yang kurang harus gagal dengan pesan yang jelas, bukan menjadi NullPointerException yang tidak terkendali
- Dampak ke kode: AsetService.atributDari dan AsetService.wajib, serta GlobalExceptionHandler.dataTidakValid
- Tes yang membuktikan: (isi dengan nama tes yang benar-benar kamu tulis, lihat bagian 3)

## Asumsi lain

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.
