import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {
    public boolean addEmployee(Employee e) throws SQLException {
        String sql = "INSERT INTO employee (id, name, department, salary) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, e.getId()); ps.setString(2, e.getName()); ps.setString(3, e.getDepartment()); ps.setDouble(4, e.getSalary());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Employee> getAllEmployees() throws SQLException {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT id, name, department, salary FROM employee ORDER BY id";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(fromResult(rs));
        }
        return list;
    }

    public Employee searchEmployee(int id) throws SQLException {
        String sql = "SELECT id, name, department, salary FROM employee WHERE id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? fromResult(rs) : null; }
        }
    }

    public boolean updateEmployee(Employee e) throws SQLException {
        String sql = "UPDATE employee SET name = ?, department = ?, salary = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getName()); ps.setString(2, e.getDepartment()); ps.setDouble(3, e.getSalary()); ps.setInt(4, e.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateSalary(int id, double salary) throws SQLException {
        String sql = "UPDATE employee SET salary = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, salary); ps.setInt(2, id); return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM employee WHERE id = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id); return ps.executeUpdate() > 0;
        }
    }

    public List<Employee> getEmployeesByDepartment(String department) throws SQLException {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT id, name, department, salary FROM employee WHERE department = ? ORDER BY id";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, department);
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) list.add(fromResult(rs)); }
        }
        return list;
    }

    public Employee getHighestPaidEmployee() throws SQLException {
        String sql = "SELECT id, name, department, salary FROM employee ORDER BY salary DESC LIMIT 1";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            return rs.next() ? fromResult(rs) : null;
        }
    }

    public Double getAverageSalary() throws SQLException {
        String sql = "SELECT AVG(salary) AS average_salary FROM employee";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            if (rs.next()) { double value = rs.getDouble("average_salary"); return rs.wasNull() ? null : value; }
        }
        return null;
    }

    private Employee fromResult(ResultSet rs) throws SQLException {
        return new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("department"), rs.getDouble("salary"));
    }
}
