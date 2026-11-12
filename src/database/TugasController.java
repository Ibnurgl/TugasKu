package database;

import java.util.List;

/**
 * Perantara antara tampilan (FormTugas) dan TugasDAO.
 */
public class TugasController {

    private final TugasDAO dao = new TugasDAO();

    public void simpan(String nama, String matkul, String deadline) {
        dao.simpan(new Tugas(nama, matkul, deadline));
    }

    public int hapus(String nama) {
        return dao.hapusByNama(nama);
    }

    public List<Tugas> tampil() {
        return dao.semua();
    }
}
