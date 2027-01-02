package id.ac.upb.asetpinjam.mahasiswa;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.kontrak.AturanDenda;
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
    Aset a = AsetFactory.buat(JenisAset.RUANG, "R6", "Lab", "20");
    AturanDenda tetap = (aset, hari) -> 42L;
    AturanDenda perHari = (aset, hari) -> hari * 1000L;

        assertEquals(42L, new LayananDenda(tetap).hitung(a, 5));
        assertEquals(5000L, new LayananDenda(perHari).hitung(a, 5));
    }
}