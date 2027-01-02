package id.ac.upb.asetpinjam.api.aset;

import java.util.List;

import org.springframework.stereotype.Service;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;

/**
 * Minggu 12: logika aplikasi di antara controller dan repository.
 * Gunakan AsetFactory dari modul core untuk membuat objek aset (jangan membuat sendiri per jenis di sini).
 */
@Service
public class AsetService {

    private final AsetRepository repository;

    public AsetService(AsetRepository repository) {
        this.repository = repository;
    }

    public AsetResponse buat(AsetRequest permintaan) {
        Aset aset = AsetFactory.buat(
                permintaan.jenis(), permintaan.kode(), permintaan.nama(), atributDari(permintaan));
        if (repository.cariByKode(aset.getKode()).isPresent()) {
            throw new AsetSudahAdaException(aset.getKode());
        }
        repository.simpan(aset);
        return AsetResponse.dari(aset);
    }

    public AsetResponse cari(String kode) {
        return repository.cariByKode(kode)
                .map(AsetResponse::dari)
                .orElseThrow(() -> new AsetTidakDitemukanException(kode));
    }

    public List<AsetResponse> semua() {
        return repository.semua().stream().map(AsetResponse::dari).toList();
    }

    public void hapus(String kode) {
        if (!repository.hapus(kode)) {
            throw new AsetTidakDitemukanException(kode);
        }
    }

    /** Memetakan atribut permintaan ke urutan yang diminta AsetFactory, sesuai jenis. */
    private static String[] atributDari(AsetRequest p) {
        if (p.jenis() == null) {
            return new String[0]; // AsetFactory yang menolak jenis null dengan IllegalArgumentException
        }
        return switch (p.jenis()) {
            case RUANG -> new String[] {wajib(p.kapasitas() == null ? null : p.kapasitas().toString(), "kapasitas")};
            case LAPTOP -> new String[] {
                wajib(p.spesifikasi(), "spesifikasi"), wajib(p.nomorInventaris(), "nomorInventaris")};
            case ALAT_LAB -> new String[] {
                wajib(p.laboratorium(), "laboratorium"), wajib(p.tingkatRisiko(), "tingkatRisiko")};
        };
    }

    private static String wajib(String nilai, String namaAtribut) {
        if (nilai == null || nilai.isBlank()) {
            throw new IllegalArgumentException("Atribut " + namaAtribut + " wajib diisi untuk jenis ini");
        }
        return nilai;
    }
}