package id.ac.upb.asetpinjam.mahasiswa;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.DendaProgresif;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;

class FactoryDanDendaTest {

    @Test
    void buatRuangMenghasilkanRuang() {
        Aset a = AsetFactory.buat(JenisAset.RUANG, "R1", "Lab 1", "30");
        assertTrue(a instanceof Ruang);
    }

    @Test
    void buatLaptopMenghasilkanLaptop() {
        Aset a = AsetFactory.buat(JenisAset.LAPTOP, "L1", "Laptop 1", "i5", "INV-1");
        assertTrue(a instanceof Laptop);
    }

    @Test
    void buatAlatLabMenghasilkanAlatLab() {
        Aset a = AsetFactory.buat(JenisAset.ALAT_LAB, "A1", "Mikroskop", "Biologi", "RENDAH");
        assertTrue(a instanceof AlatLab);
    }

    @Test
    void jenisNullDitolak() {
        assertThrows(IllegalArgumentException.class,
            () -> AsetFactory.buat(null, "X", "X", "1"));
    }

    @Test
    void jumlahAtributSalahDitolak() {
        assertThrows(IllegalArgumentException.class,
            () -> AsetFactory.buat(JenisAset.LAPTOP, "L1", "Laptop", "i5"));
    }

    @Test
    void kapasitasBukanAngkaDitolak() {
        assertThrows(IllegalArgumentException.class,
            () -> AsetFactory.buat(JenisAset.RUANG, "R1", "Lab", "abc"));
    }

    @Test
    void layananDendaMenolakStrategiNull() {
        assertThrows(IllegalArgumentException.class, () -> new LayananDenda(null));
    }

    @Test
    void layananDendaMemakaiStrategiYangDisuntikkan() {
        Aset a = AsetFactory.buat(JenisAset.RUANG, "R1", "Lab", "30");
        long flat = new LayananDenda(new DendaFlat()).hitung(a, 3);
        long progresif = new LayananDenda(new DendaProgresif()).hitung(a, 3);
        assertNotEquals(flat, progresif);
    }
}