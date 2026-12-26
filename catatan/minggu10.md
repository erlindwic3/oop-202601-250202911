# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Saya melengkapi `AsetFactory.buat` sebagai pola Factory, sehingga aset dibuat
lewat satu pintu sesuai jenisnya (RUANG, LAPTOP, ALAT_LAB) dengan validasi
jumlah atribut, angka, dan jenis. Saya mengubah `LayananDenda` agar menerima
`AturanDenda` lewat konstruktor sebagai pola Strategy, dan menolak strategi
null. Saya juga menulis 11 tes sendiri di folder `mahasiswa/` untuk Factory
dan Strategy, serta (isi: tes untuk keputusan di docs/asumsi.md).

## Keputusan desain
Kapasitas ruang nol atau negatif saya tolak dengan IllegalArgumentException,
karena ruang tanpa kapasitas tidak masuk akal. Tingkat risiko dibaca dengan
trim dan toUpperCase supaya tidak sensitif huruf besar-kecil. Tes yang
menurut saya paling penting: (isi dengan alasanmu sendiri).

## Kendala
Kendala yang saya alami adalah menentukan urutan dan jumlah atribut pada setiap jenis aset, serta memahami cara memasukkan `AturanDenda` melalui konstruktor. Saya mengatasinya dengan memeriksa kembali kode dan menjalankan tes hingga berhasil.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: draf `AsetFactory.buat`, `LayananDenda`, dan
  kerangka tes Factory dan Strategy. (Tambahkan bagian lain kalau ada.)
- Prompt utama:
 1. "Saya sedang mengerjakan bagian Factory Pattern, tetapi masih bingung bagaimana menentukan jenis aset berdasarkan input yang dimasukkan. Bagaimana cara kerja method AsetFactory.buat?"
2. "Saya ingin menerapkan Strategy Pattern pada LayananDenda. Apakah AturanDenda sebaiknya dimasukkan melalui konstruktor? Saya ingin memahami cara penerapannya."
3. "Saya sudah mencoba membuat pengujian untuk Factory dan Strategy, tetapi ingin memastikan apakah pengujian yang saya buat sudah mencakup kondisi input benar dan input salah. Bagian apa saja yang perlu diperiksa?"
