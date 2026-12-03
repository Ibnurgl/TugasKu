package database;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;

/**
 * Perantara antara tampilan (FormTugas) dan TugasDAO.
 */
@Controller
@Transactional
public class TugasController {

    @Autowired
    private TugasDAO dao;

    public void simpan(String nama, String matkul, String deadline) {
        dao.simpan(new Tugas(nama, matkul, deadline));
    }

    public void ubah(int indexBaris, String nama, String matkul, String deadline) {
        List<Tugas> daftar = dao.semua();
        if (indexBaris >= 0 && indexBaris < daftar.size()) {
            Tugas t = daftar.get(indexBaris);
            t.setNamaTugas(nama);
            t.setMataKuliah(matkul);
            t.setDeadline(deadline);
            dao.ubah(t);
        }
    }

    public int hapus(String nama) {
        return dao.hapusByNama(nama);
    }

    public List<Tugas> tampil() {
        return dao.semua();
    }
}