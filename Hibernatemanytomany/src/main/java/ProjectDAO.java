import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProjectDAO {

    public void save(ProjectDAO p) {
        Transaction tx = null;

        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {

            tx = session.beginTransaction();
            session.save(p);
            tx.commit();

        } catch (Exception ex) {
            if (tx != null) tx.rollback();
        }
    }
}