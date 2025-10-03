import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeDAO {
    // Add a new employee (CREATE)
    public void addEmployee(Scanner scanner) {
        System.out.print("Enter employee name: ");
        String name = scanner.nextLine();
        System.out.print("Enter department: ");
        String department = scanner.nextLine();
        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();  // Consume newline

        String sql = "INSERT INTO employees (name, department, salary) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            pstmt.setString(2, department);
            pstmt.setDouble(3, salary);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Employee added successfully!");
            } else {
                System.out.println("Failed to add employee.");
            }
        } catch (SQLException e) {
            System.err.println("Error adding employee: " + e.getMessage());
        }
    }

    // View all employees (READ)
    public void viewEmployees() {
        String sql = "SELECT * FROM employees";
        List<Employee> employees = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Employee emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setDepartment(rs.getString("department"));
                emp.setSalary(rs.getDouble("salary"));
                employees.add(emp);
            }

            if (employees.isEmpty()) {
                System.out.println("No employees found.");
            } else {
                System.out.println("\n--- Employee List ---");
                for (Employee emp : employees) {
                    System.out.println(emp);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error viewing employees: " + e.getMessage());
        }
    }

    // Update an employee (UPDATE)
    public void updateEmployee(Scanner scanner) {
        System.out.print("Enter employee ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();  // Consume newline

        System.out.print("Enter new name (or press Enter to skip): ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter new department (or press Enter to skip): ");
        String department = scanner.nextLine().trim();
        System.out.print("Enter new salary (or press Enter to skip): ");
        String salaryInput = scanner.nextLine().trim();
        double salary = 0;
        boolean updateSalary = !salaryInput.isEmpty();
        if (updateSalary) {
            salary = Double.parseDouble(salaryInput);
        }

        String sql = "UPDATE employees SET ";
        boolean hasUpdates = false;
        if (!name.isEmpty()) {
            sql += "name = ?, ";
            hasUpdates = true;
        }
        if (!department.isEmpty()) {
            sql += "department = ?, ";
            hasUpdates = true;
        }
        if (updateSalary) {
            sql += "salary = ?, ";
            hasUpdates = true;
        }
        if (!hasUpdates) {
            System.out.println("No updates provided.");
            return;
        }
        sql = sql.substring(0, sql.length() - 2);  // Remove trailing comma
        sql += " WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            int paramIndex = 1;
            if (!name.isEmpty()) pstmt.setString(paramIndex++, name);
            if (!department.isEmpty()) pstmt.setString(paramIndex++, department);
            if (updateSalary) pstmt.setDouble(paramIndex++, salary);
            pstmt.setInt(paramIndex, id);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Employee updated successfully!");
            } else {
                System.out.println("No employee found with ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error updating employee: " + e.getMessage());
        }
    }

    // Delete an employee (DELETE)
    public void deleteEmployee(Scanner scanner) {
        System.out.print("Enter employee ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();  // Consume newline

        String sql = "DELETE FROM employees WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Employee deleted successfully!");
            } else {
                System.out.println("No employee found with ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error deleting employee: " + e.getMessage());
        }
    }
}

// Simple Employee model class
class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Department: %s, Salary: $%.2f", id, name, department, salary);
    }
}
