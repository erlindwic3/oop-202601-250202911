package id.ac.upb.asetpinjam.jadwal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import id.ac.upb.asetpinjam.model.Peminjaman;

/**
 * Jadwal peminjaman di memori.
 *
 * <p>Minggu 7: bentrok, semuaUrutMulai, perAset, hapus. Minggu 9: ajukan (melempar exception).
 * tambah() DISEDIAKAN dan sengaja TIDAK memeriksa apa pun.
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah apa adanya tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    /**
     * true jika {@code baru} bentrok dengan peminjaman yang sudah ada untuk ASET YANG SAMA.
     * Definisi "bentrok" di batas waktu (selesai sama dengan mulai): KEPUTUSAN: half-open,
     * yaitu selesai == mulai TIDAK dianggap bentrok (lihat docs/asumsi.md).
     */
    public boolean bentrok(Peminjaman baru) {
        String kodeAsetBaru = baru.getAset().getKode();
        for (Peminjaman p : daftar) {
            if (!p.getAset().getKode().equals(kodeAsetBaru)) {
                continue; // aset beda, tidak mungkin bentrok
            }
            boolean tumpangTindih = baru.getMulai().isBefore(p.getSelesai())
                    && p.getMulai().isBefore(baru.getSelesai());
            if (tumpangTindih) {
                return true;
            }
        }
        return false;
    }

    /** Semua peminjaman, diurutkan menurut waktu mulai (menaik). */
    public List<Peminjaman> semuaUrutMulai() {
        List<Peminjaman> hasil = new ArrayList<>(daftar);
        hasil.sort(Comparator.comparing(Peminjaman::getMulai));
        return hasil;
    }

    /** Peminjaman dikelompokkan menurut kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        Map<String, List<Peminjaman>> hasil = new HashMap<>();
        for (Peminjaman p : daftar) {
            hasil.computeIfAbsent(p.getAset().getKode(), k -> new ArrayList<>()).add(p);
        }
        return hasil;
    }

    /** Hapus peminjaman berdasarkan id. True jika ada yang terhapus. */
    public boolean hapus(String id) {
        return daftar.removeIf(p -> p.getId().equals(id));
    }

    /**
     * TODO minggu 9: periksa lalu tambahkan.
     * Bentrok: PeminjamanBentrokException. Peminjam sudah memegang {@link #kuotaLaptop()} laptop yang
     * aktif (status DISETUJUI atau DIPINJAM) dan mengajukan laptop lagi: KuotaHabisException.
     */
    public void ajukan(Peminjaman baru) {
        throw new UnsupportedOperationException("TODO minggu 9: ajukan");
    }
}