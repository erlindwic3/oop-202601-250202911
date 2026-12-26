package id.ac.upb.asetpinjam.mahasiswa;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.exception.StatusTidakSahException;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Kondisi;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

class AturanMahasiswaTest {

    private static final LocalDateTime JAM_09 = LocalDateTime.of(2026, 11, 20, 9, 0);
    private static final LocalDateTime JAM_11 = LocalDateTime.of(2026, 11, 20, 11, 0);
    private static final LocalDateTime JAM_13 = LocalDateTime.of(2026, 11, 20, 13, 0);

    // ASUMSI: konstruktor Peminjam(String id, String nama)
    private static Peminjam peminjam(String id) {
        return new Peminjam(id, "Nama " + id);
    }

    // ASUMSI: konstruktor Peminjaman(String id, Peminjam, Aset, LocalDateTime mulai, LocalDateTime selesai)
    private static Peminjaman pinjam(String id, Peminjam p, Aset aset,
                                     LocalDateTime mulai, LocalDateTime selesai) {
        return new Peminjaman(id, p, aset, mulai, selesai);
    }

    private static Aset ruang(String kode) {
        return AsetFactory.buat(JenisAset.RUANG, kode, "Ruang " + kode, "20");
    }

    // ---------- A-06: DITOLAK/DIBATALKAN tidak menempati jadwal ----------

    @Test
    void ditolakTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        Aset r = ruang("R1");
        Peminjaman lama = pinjam("P1", peminjam("U1"), r, JAM_09, JAM_11);
        lama.ubahStatus(StatusPeminjaman.DITOLAK);
        jadwal.tambah(lama);

        assertFalse(jadwal.bentrok(pinjam("P2", peminjam("U2"), r, JAM_09, JAM_11)));
    }

    @Test
    void dibatalkanTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        Aset r = ruang("R2");
        Peminjaman lama = pinjam("P1", peminjam("U1"), r, JAM_09, JAM_11);
        lama.ubahStatus(StatusPeminjaman.DISETUJUI);
        lama.ubahStatus(StatusPeminjaman.DIBATALKAN);
        jadwal.tambah(lama);

        assertFalse(jadwal.bentrok(pinjam("P2", peminjam("U2"), r, JAM_09, JAM_11)));
    }

    // ---------- A-07: aset sama dua kali sehari boleh jika tidak bentrok ----------

    @Test
    void asetSamaDuaKaliSehariBolehJikaTidakBentrok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        Peminjam u = peminjam("U1");
        Aset r = ruang("R3");

        assertDoesNotThrow(() -> {
            jadwal.ajukan(pinjam("P1", u, r, JAM_09, JAM_11));
            jadwal.ajukan(pinjam("P2", u, r, JAM_11, JAM_13));
        });
        assertEquals(2, jadwal.semuaUrutMulai().size());
    }

    // ---------- A-09: aset rusak setelah disetujui, petugas membatalkan ----------

    @Test
    void disetujuiBisaDibatalkanLaluAsetRusakTidakBisaDipinjam() {
        Aset r = ruang("R4");
        Peminjaman p = pinjam("P1", peminjam("U1"), r, JAM_09, JAM_11);
        p.ubahStatus(StatusPeminjaman.DISETUJUI);

        r.setKondisi(Kondisi.RUSAK_BERAT);
        p.ubahStatus(StatusPeminjaman.DIBATALKAN);

        assertEquals(StatusPeminjaman.DIBATALKAN, p.getStatus());
        assertFalse(r.bisaDipinjam());
    }

    // ---------- A-10: DIAJUKAN tidak boleh langsung DIBATALKAN ----------

    @Test
    void diajukanTidakBisaLangsungDibatalkan() {
        Peminjaman p = pinjam("P1", peminjam("U1"), ruang("R5"), JAM_09, JAM_11);

        assertThrows(StatusTidakSahException.class,
                () -> p.ubahStatus(StatusPeminjaman.DIBATALKAN));
        assertEquals(StatusPeminjaman.DIAJUKAN, p.getStatus());
    }
}