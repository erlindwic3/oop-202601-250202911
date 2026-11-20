package id.ac.upb.asetpinjam.mahasiswa;


import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.TestSupport;
import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjaman;

/**
 * FOLDER INI MILIK ANDA. Tulis tes Anda sendiri di sini (minggu 7 dan seterusnya).
 *
 * <p>Tes dosen sengaja tidak menentukan: apakah peminjaman 09:00-11:00 dan 11:00-13:00 pada aset yang sama
 * bentrok? Putuskan, catat alasannya di docs/asumsi.md, lalu tuliskan tesnya di sini.
 * Hapus @Disabled setelah Anda mengisinya.
 *
 * <p>Syarat minggu 10: folder ini memuat minimal 8 tes (tidak termasuk contoh bawaan ini).
 */
class BatasBentrokTest {

    @Test
    void selesaiSamaDenganMulaiTidakDianggapBentrok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        var p = TestSupport.peminjam("P1");
        jadwal.tambah(pinjam("1", p, TestSupport.ruang("R-1"), 9, 10)); // selesai jam 10
        Peminjaman baru = pinjam("2", p, TestSupport.ruang("R-1"), 10, 11); // mulai jam 10

        assertThat(jadwal.bentrok(baru)).isFalse(); // keputusan: half-open, tidak bentrok
    }
}
