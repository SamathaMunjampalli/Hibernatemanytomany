import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();

        /* 1️⃣ CREATE EMPLOYEES */
        EmployeeEntity emp1 = new EmployeeEntity();
        emp1.setEmpName("Ramesh Kumar");
        emp1.setSal(55000);

        service.saveOrUpdateEmployee(emp1);   // MUST save first
        System.out.println("Saved Employee 1 ID: " + emp1.getEmpId());

        EmployeeEntity emp2 = new EmployeeEntity();
        emp2.setEmpName("Sita Devi");
        emp2.setSal(60000);

        service.saveOrUpdateEmployee(emp2);
        System.out.println("Saved Employee 2 ID: " + emp2.getEmpId());

        /* 2️⃣ CREATE PROJECTS */
        ProjectEntity p1 = new ProjectEntity();
        p1.setProjectName("Banking App");

        ProjectEntity p2 = new ProjectEntity();
        p2.setProjectName("E-Commerce App");

        /* 3️⃣ ASSIGN PROJECTS */
        service.assignProject(emp1, p1);
        service.assignProject(emp1, p2);

        /* 4️⃣ READ EMPLOYEE BY ID */
        EmployeeEntity e = service.getEmployee(emp1.getEmpId());
        System.out.println("Fetched employee: " + e);

        /* 5️⃣ READ ALL EMPLOYEES */
        List<EmployeeEntity> allEmps = service.getAllEmployees();
        System.out.println("All employees:");
        allEmps.forEach(System.out::println);

        /* 6️⃣ UPDATE EMPLOYEE */
        e.setSal(58000);
        service.saveOrUpdateEmployee(e);
        System.out.println("Employee updated successfully.");

        /* 7️⃣ DELETE EMPLOYEE */
        service.deleteEmployee(emp2.getEmpId());
        System.out.println("Employee deleted successfully.");

        System.out.println("✅ CRUD operations completed successfully.");
    }
}
