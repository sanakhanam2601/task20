# Employee Management System (Java + MySQL JDBC)

Beginner-friendly console application with CRUD and salary/department reports, using the existing `college_db.employee` table.

## 1. Database setup

Run `employee_db.sql` in MySQL Workbench. If you already created the table as shown in your instructions, you can skip this SQL script.

Expected table columns:

- `id` INT PRIMARY KEY
- `name` VARCHAR(100)
- `department` VARCHAR(50)
- `salary` DOUBLE

## 2. JDBC driver setup

Download MySQL Connector/J from the official MySQL website. Place the connector JAR in this project folder (or use the path where you saved it).

## 3. Connection settings

`DBConnection.java` is configured for:
- Host: localhost
- Port: 3306
- Database: college_db
- Username: root
- Password: Admin@123

**Security note:** This project is configured with the password supplied for local setup. Do not publish real passwords in a public GitHub repository. Before pushing publicly, remove the password from source or replace it with an environment variable and rotate any password that has been exposed.

## 4. Run in VS Code terminal

Open a terminal in this project folder. Replace `mysql-connector-j-8.x.x.jar` below with the exact connector filename you downloaded.

### Windows PowerShell

```powershell
javac -cp ".;mysql-connector-j-8.x.x.jar" *.java
java -cp ".;mysql-connector-j-8.x.x.jar" Main
```

### Windows CMD

```cmd
javac -cp ".;mysql-connector-j-8.x.x.jar" *.java
java -cp ".;mysql-connector-j-8.x.x.jar" Main
```

If you placed the connector in another folder, use its full path in the classpath.

## Menu

1. Add Employee
2. View All Employees
3. Search Employee
4. Update Employee Details
5. Update Employee Salary
6. Delete Employee
7. Display Employees by Department
8. Display Highest Paid Employee
9. Display Average Salary
10. Exit

## Files

- `DBConnection.java`: JDBC connection
- `Employee.java`: employee model
- `EmployeeDAO.java`: SQL operations using PreparedStatement and ResultSet
- `EmployeeService.java`: service methods and display handling
- `Main.java`: menu, validation and user interaction
- `employee_db.sql`: table setup script
