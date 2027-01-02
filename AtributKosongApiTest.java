package id.ac.upb.asetpinjam.api.mahasiswa;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class AtributKosongApiTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void ruangTanpaKapasitasMengembalikan400() throws Exception {
        mvc.perform(post("/api/aset")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"jenis\":\"RUANG\",\"kode\":\"R-X1\",\"nama\":\"Tanpa kapasitas\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void laptopTanpaNomorInventarisMengembalikan400() throws Exception {
        mvc.perform(post("/api/aset")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"jenis\":\"LAPTOP\",\"kode\":\"L-X1\",\"nama\":\"Laptop\",\"spesifikasi\":\"i5\"}"))
                .andExpect(status().isBadRequest());
    }
}