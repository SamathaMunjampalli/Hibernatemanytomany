import java.util.HashSet;
import java.util.Set;

public class EmployeeEntity {

    private int empId;               // primary key
    private String empName;          // employee name
    private double sal;              // salary

    // Many-to-many relationship with ProjectEntity
    private Set<ProjectEntity> projects = new HashSet<ProjectEntity>();

    // Default constructor
    public EmployeeEntity() {
        super();
    }

    // Parameterized constructor
    public EmployeeEntity(int empId, String empName, double sal) {
        super();
        this.empId = empId;
        this.empName = empName;
        this.sal = sal;
    }

    // Getter and Setter for empId
    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    // Getter and Setter for empName
    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    // Getter and Setter for sal
    public double getSal() {
        return sal;
    }

    public void setSal(double sal) {
        this.sal = sal;
    }

    // Getter and Setter for projects
    public Set<ProjectEntity> getProjects() {
        return projects;
    }

    public void setProjects(Set<ProjectEntity> projects) {
        this.projects = projects;
    }

    // Convenience method to add a project
    public void addProject(ProjectEntity project) {
        this.projects.add(project);
    }

    // hashCode and equals
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + empId;
        result = prime * result + ((empName == null) ? 0 : empName.hashCode());
        long temp;
        temp = Double.doubleToLongBits(sal);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        EmployeeEntity other = (EmployeeEntity) obj;
        if (empId != other.empId)
            return false;
        if (empName == null) {
            if (other.empName != null)
                return false;
        } else if (!empName.equals(other.empName))
            return false;
        if (Double.doubleToLongBits(sal) != Double.doubleToLongBits(other.sal))
            return false;
        return true;
    }

    // toString
    @Override
    public String toString() {
        return "EmployeeEntity [empId=" + empId + ", empName=" + empName + ", sal=" + sal + ", projects=" + projects + "]";
    }
}