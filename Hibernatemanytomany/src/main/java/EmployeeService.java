import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class EmployeeService {

    // CREATE / UPDATE
    public void saveOrUpdateEmployee(EmployeeEntity emp) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.saveOrUpdate(emp);
            tx.commit();
            System.out.println("Employee saved/updated: " + emp);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // READ by ID
    public EmployeeEntity getEmployee(int empId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(EmployeeEntity.class, empId);
        }
    }

    // READ all
    public List<EmployeeEntity> getAllEmployees() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from EmployeeEntity", EmployeeEntity.class).list();
        }
    }

    // DELETE
    public void deleteEmployee(int empId) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            EmployeeEntity emp = session.get(EmployeeEntity.class, empId);
            if (emp != null) {
                session.delete(emp);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    // ASSIGN PROJECT
    public void assignProject(EmployeeEntity emp, ProjectEntity project) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            EmployeeEntity managedEmp = session.get(EmployeeEntity.class, emp.getEmpId());
            managedEmp.getProjects().add(project);

            session.saveOrUpdate(managedEmp);
            tx.commit();

            System.out.println("Project assigned successfully");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}
