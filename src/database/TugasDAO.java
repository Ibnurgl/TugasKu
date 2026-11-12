package database;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 * Akses data tabel "tugas" menggunakan Hibernate.
 */
public class TugasDAO {

    public void simpan(Tugas tugas) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(tugas);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public void ubah(Tugas tugas) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(tugas);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public int hapusByNama(String namaTugas) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            int jumlah = session.createQuery("DELETE FROM Tugas WHERE namaTugas = :nama")
                    .setParameter("nama", namaTugas)
                    .executeUpdate();
            tx.commit();
            return jumlah;
        } catch (RuntimeException e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public List<Tugas> semua() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Tugas ORDER BY id", Tugas.class).list();
        }
    }
}
