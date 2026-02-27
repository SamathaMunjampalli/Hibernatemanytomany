import org.hibernate.Session;
import org.hibernate.Transaction;
public class EmployeeDAO {

    public void save(EmployeeEntity e) {
        Transaction tx = null;
        try (Session session =
                HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(e);
            tx.commit();

        } catch (Exception ex) {
            if (tx != null) tx.rollback();
        }
    }
    public void update(EmployeeEntity emp) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            // Update employee
            session.update(emp);

            tx.commit();
            System.out.println("Employee updated successfully");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

}
