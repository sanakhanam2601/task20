import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final EmployeeService service = new EmployeeService();

    public static void main(String[] args) {
        System.out.println("Employee Management System - college_db");
        while (true) {
            menu();
            int choice = readInt("Enter Your Choice: ");
            try {
                switch (choice) {
                    case 1: addEmployee(); break;
                    case 2: service.viewAll(); break;
                    case 3: service.search(readInt("Enter Employee ID: ")); break;
                    case 4: updateDetails(); break;
                    case 5: updateSalary(); break;
                    case 6: service.delete(readInt("Enter Employee ID to delete: ")); break;
                    case 7: service.byDepartment(readText("Enter department: ")); break;
                    case 8: service.highestPaid(); break;
                    case 9: service.averageSalary(); break;
                    case 10: System.out.println("Thank you! Exiting..."); sc.close(); return;
                    default: System.out.println("Invalid choice. Please select 1-10.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
                System.out.println("Check MySQL is running, database/table exists, and JDBC credentials are correct.");
            }
            System.out.println();
        }
    }

    private static void menu() {
        System.out.println("========== EMPLOYEE MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Employee Details");
        System.out.println("5. Update Employee Salary");
        System.out.println("6. Delete Employee");
        System.out.println("7. Display Employees by Department");
        System.out.println("8. Display Highest Paid Employee");
        System.out.println("9. Display Average Salary");
        System.out.println("10. Exit");
    }

    private static void addEmployee() throws SQLException {
        int id = readInt("Enter ID: "); String name = readText("Enter name: ");
        String dept = readText("Enter department: "); double salary = readDouble("Enter salary: ");
        if (salary < 0) { System.out.println("Salary cannot be negative."); return; }
        service.add(new Employee(id, name, dept, salary));
    }

    private static void updateDetails() throws SQLException {
        int id = readInt("Enter employee ID: ");
        if (serviceExists(id)) {
            String name = readText("Enter new name: "); String dept = readText("Enter new department: ");
            double salary = readDouble("Enter new salary: ");
            if (salary < 0) { System.out.println("Salary cannot be negative."); return; }
            service.update(new Employee(id, name, dept, salary));
        }
    }

    
    private static boolean serviceExists(int id) throws SQLException {
        EmployeeDAO dao = new EmployeeDAO();
        Employee e = dao.searchEmployee(id);
        if (e == null) { System.out.println("Employee ID not found."); return false; }
        System.out.println("Current details: " + e);
        return true;
    }

    private static void updateSalary() throws SQLException {
        int id = readInt("Enter employee ID: "); 
        double salary = readDouble("Enter new salary: ");
        if (salary < 0) { System.out.println("Salary cannot be negative."); return; }
        service.updateSalary(id, salary);
    }

    private static int readInt(String prompt) {
        while (true) { System.out.print(prompt);
             try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid integer."); } }
    }
    private static double readDouble(String prompt) {
        while (true) { System.out.print(prompt);
             try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid number."); } }
    }
    private static String readText(String prompt) { System.out.print(prompt); return sc.nextLine().trim(); }
}
