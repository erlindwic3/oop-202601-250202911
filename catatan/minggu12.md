# Catatan Minggu 12: REST API Dasar dengan Spring Boot

## Yang saya kerjakan
Saya mengisi `AsetService`, `AsetController`, dan `GlobalExceptionHandler`pada modul api. Controller hanya menerima permintaan HTTP dan memanggil service. Service membuat objek aset lewat `AsetFactory`, menyimpannya di repository, dan mengembalikan `AsetResponse`. Empat endpoint sudah berjalan: POST mengembalikan 201, GET daftar 200, GET per kode 200 atau 404, dan DELETE 204 atau 404. Enam tes `Minggu12AsetApiTest` lulus.

## Keputusan desain
Atribut yang wajib untuk tiap jenis aset saya periksa di `AsetService`. Bila kosong, service melempar IllegalArgumentException yang diubah menjadi HTTP 400 oleh `GlobalExceptionHandler`, sehingga tidak ada NullPointerException. Aset yang tidak ditemukan melempar `AsetTidakDitemukanException` dan diubah menjadi HTTP 404. Controller sengaja tidak berisi logika bisnis. Keputusan ini saya catat di docs/asumsi.md.

## Kendala
Modul api bergantung pada modul core, jadi setelah core berubah saya harus menjalankan `mvn -pl core install -DskipTests` lebih dulu supaya api memakai versi terbaru. Log tes juga menunjukkan terminal baru saya masih memakai Java 25, padahal repo memakai JDK 21, sehingga saya mengatur ulang JAVA_HOME dan PATH. (Tambahkan kendala lain yang benar-benar kamu alami.)

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: `AsetService`, `AsetController`, dan `GlobalExceptionHandler`, serta penjelasan alur controller, service, dan repository.
- Prompt utama:
  1. Saya menempelkan docs minggu 12 dan panduan Spring Boot, lalu meminta AI merangkum tugasnya.
  2. Saya menempelkan kerangka controller, service, request, response, repository, exception handler, dan tes, agar kode disesuaikan dengan proyek saya.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: (isi sendiri, atau tulis "tidak ada")
- Satu hal yang saya pahami lebih baik sekarang: controller hanya mengurus HTTP, service mengurus logika aplikasi, dan repository mengurus
  penyimpanan, sehingga tiap lapisan bisa diganti tanpa mengubah yang lain. Misalnya repository in-memory nanti diganti JDBC tanpa mengubah controller.