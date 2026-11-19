package database;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class TugasDAO {

    @Autowired
    private SessionFactory sessionFactory;

    private Session session() {
        return sessionFactory.getCurrentSession();
    }

    public void simpan(Tugas tugas) {
        session().save(tugas);
    }

    public void ubah(Tugas tugas) {
        session().update(tugas);
    }

    public int hapusByNama(String namaTugas) {
        return session().createQuery("DELETE FROM Tugas WHERE namaTugas = :nama")
                .setParameter("nama", namaTugas)
                .executeUpdate();
    }

    public List<Tugas> semua() {
        return session().createQuery("FROM Tugas ORDER BY id", Tugas.class).list();
    }
}