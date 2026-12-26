package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }

    /**
     * Buat aset sesuai jenis. Urutan atribut:
     * RUANG    : [kapasitas]
     * LAPTOP   : [spesifikasi, nomorInventaris]
     * ALAT_LAB : [laboratorium, tingkatRisiko (nama enum TingkatRisiko)]
     * Jumlah atribut salah, angka tidak valid, atau jenis null: IllegalArgumentException.
     */
    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        if (jenis == null) {
            throw new IllegalArgumentException("Jenis aset tidak boleh null");
        }
        if (atribut == null) {
            throw new IllegalArgumentException("Atribut tidak boleh null");
        }
        switch (jenis) {
            case RUANG:
                periksaJumlah(atribut, 1);
                return new Ruang(kode, nama, ubahKeKapasitas(atribut[0]));
            case LAPTOP:
                periksaJumlah(atribut, 2);
                return new Laptop(kode, nama, atribut[0], atribut[1]);
            case ALAT_LAB:
                periksaJumlah(atribut, 2);
                return new AlatLab(kode, nama, atribut[0], ubahKeRisiko(atribut[1]));
            default:
                throw new IllegalArgumentException("Jenis tidak dikenal: " + jenis);
        }
    }

    private static void periksaJumlah(String[] atribut, int diharapkan) {
        if (atribut.length != diharapkan) {
            throw new IllegalArgumentException(
                    "Jumlah atribut harus " + diharapkan + " tetapi " + atribut.length);
        }
    }

    private static int ubahKeKapasitas(String teks) {
        if (teks == null) {
            throw new IllegalArgumentException("Kapasitas tidak boleh null");
        }
        try {
            int nilai = Integer.parseInt(teks.trim());
            if (nilai <= 0) {
                throw new IllegalArgumentException("Kapasitas harus lebih dari 0");
            }
            return nilai;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Kapasitas bukan angka: " + teks);
        }
    }

    private static TingkatRisiko ubahKeRisiko(String teks) {
        if (teks == null) {
            throw new IllegalArgumentException("Tingkat risiko tidak boleh null");
        }
        try {
            return TingkatRisiko.valueOf(teks.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Tingkat risiko tidak valid: " + teks);
        }
    }
}