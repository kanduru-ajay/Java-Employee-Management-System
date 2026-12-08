import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeDAO dao = new EmployeeDAO();

    public static void main(String[] args) {
        // Verify database connection before showing the menu.
        try (var ignored = DBConnection.getConnection()) {
            System.out.println("Database connected successfully.");
        } catch (Exception e) {
            System.out.println("Database connection failed: " + e.getMessage());
            System.out.println("Check MySQL is running, schema.sql is executed, and credentials are correct.");
            return;
        }

        int choice;
        do {
            printMenu();
            choice = readInt("Enter choice: ");

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> searchEmployee();
                case 4 -> updateSalary();
                case 5 -> deleteEmployee();
                case 0 -> System.out.println("Thank you. Exiting...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee by ID");
        System.out.println("4. Update Employee Salary");
        System.out.println("5. Delete Employee");
        System.out.println("0. Exit");
    }

    private static void addEmployee() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Department: ");
        String department = scanner.nextLine().trim();
        double salary = readDouble("Salary: ");

        if (name.isBlank() || email.isBlank() || department.isBlank() || salary < 0) {
            System.out.println("Please enter valid employee details.");
            return;
        }

        boolean added = dao.addEmployee(new Employee(name, email, department, salary));
        System.out.println(added ? "Employee added successfully." : "Employee was not added.");
    }

    private static void viewEmployees() {
        List<Employee> employees = dao.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
        } else {
            employees.forEach(System.out::println);
        }
    }

    private static void searchEmployee() {
        int id = readInt("Enter employee ID: ");
        Employee employee = dao.getEmployeeById(id);
        System.out.println(employee == null ? "Employee not found." : employee);
    }

    private static void updateSalary() {
        int id = readInt("Enter employee ID: ");
        double salary = readDouble("Enter new salary: ");
        if (salary < 0) {
            System.out.println("Salary cannot be negative.");
            return;
        }
        System.out.println(dao.updateSalary(id, salary)
                ? "Salary updated successfully." : "No employee updated.");
    }

    private static void deleteEmployee() {
        int id = readInt("Enter employee ID to delete: ");
        System.out.println(dao.deleteEmployee(id)
                ? "Employee deleted successfully." : "No employee deleted.");
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
