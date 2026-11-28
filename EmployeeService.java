import java.sql.SQLException;
import java.util.List;

public class EmployeeService {
    private final EmployeeDAO dao = new EmployeeDAO();

    public void add(Employee e) throws SQLException { System.out.println(dao.addEmployee(e) ? "Employee added successfully." : "Employee was not added."); }
    public void viewAll() throws SQLException { showList(dao.getAllEmployees()); }
    public void search(int id) throws SQLException { Employee e = dao.searchEmployee(id); System.out.println(e == null ? "Employee not found." : e); }
    public void update(Employee e) throws SQLException { System.out.println(dao.updateEmployee(e) ? "Employee details updated." : "Employee ID not found."); }
    public void updateSalary(int id, double salary) throws SQLException { System.out.println(dao.updateSalary(id, salary) ? "Salary updated." : "Employee ID not found."); }
    public void delete(int id) throws SQLException { System.out.println(dao.deleteEmployee(id) ? "Employee deleted." : "Employee ID not found."); }
    public void byDepartment(String dept) throws SQLException { showList(dao.getEmployeesByDepartment(dept)); }
    public void highestPaid() throws SQLException { Employee e = dao.getHighestPaidEmployee(); System.out.println(e == null ? "No employee records found." : "Highest paid employee:\n" + e); }
    public void averageSalary() throws SQLException { Double avg = dao.getAverageSalary(); System.out.println(avg == null ? "No employee records found." : "Average salary: ₹" + avg); }

    private void showList(List<Employee> list) {
        if (list.isEmpty()) System.out.println("No employee records found.");
        else for (Employee e : list) System.out.println(e);
    }
}
