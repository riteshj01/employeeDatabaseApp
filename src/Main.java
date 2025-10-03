import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        System.out.println("=== Employee Database App ===");
        int choice;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    dao.addEmployee(scanner);
                    break;
                case 2:
                    dao.viewEmployees();
                    break;
                case 3:
                    dao.updateEmployee(scanner);
                    break;
                case 4:
                    dao.deleteEmployee(scanner);
                    break;
                case 5:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 5);

        scanner.close();
        DatabaseConnection.closeConnection(null);  // Not strictly needed, but good practice
    }
}