import java.io.*;
import java.util.*;

class Employee implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private double salary;

    public Employee() {}

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return "Employee [ID=" + id + ", Name=" + name + ", Salary=" + salary + "]";
    }
}

class Main3 {
    private static final String FILE_NAME = "employees.dat";
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Delete Employee by ID");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    displayAllEmployees();
                    break;
                case 3:
                    searchEmployee();
                    break;
                case 4:
                    deleteEmployee();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void addEmployee() {
        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Employee Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Employee Salary: ");
            double salary = Double.parseDouble(scanner.nextLine());

            Employee emp = new Employee(id, name, salary);

            List<Employee> employees = readEmployeesFromFile();
            employees.add(emp);
            writeEmployeesToFile(employees);

            System.out.println("Employee added successfully.");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter correct data types.");
        } catch (IOException e) {
            System.out.println("Error handling the file.");
        }
    }

    private static void displayAllEmployees() {
        try {
            List<Employee> employees = readEmployeesFromFile();
            if (employees.isEmpty()) {
                System.out.println("No employees found.");
                return;
            }
            System.out.println("\nList of Employees:");
            for (Employee emp : employees) {
                System.out.println(emp);
            }
        } catch (IOException e) {
            System.out.println("Error reading the employee file.");
        }
    }

    private static void searchEmployee() {
        try {
            System.out.print("Enter Employee ID to search: ");
            int id = Integer.parseInt(scanner.nextLine());

            List<Employee> employees = readEmployeesFromFile();
            boolean found = false;
            for (Employee emp : employees) {
                if (emp.getId() == id) {
                    System.out.println("Employee Found: " + emp);
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Employee with ID " + id + " not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        } catch (IOException e) {
            System.out.println("Error reading the employee file.");
        }
    }

    private static void deleteEmployee() {
        try {
            System.out.print("Enter Employee ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine());

            List<Employee> employees = readEmployeesFromFile();
            boolean removed = employees.removeIf(emp -> emp.getId() == id);

            if (removed) {
                writeEmployeesToFile(employees);
                System.out.println("Employee deleted successfully.");
            } else {
                System.out.println("Employee with ID " + id + " not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        } catch (IOException e) {
            System.out.println("Error handling the file.");
        }
    }

    // Helper method to read employees from file
    private static List<Employee> readEmployeesFromFile() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Employee>) ois.readObject();
        } catch (EOFException e) {
            return new ArrayList<>(); // Empty file
        } catch (ClassNotFoundException e) {
            throw new IOException("Class not found", e);
        }
    }

    // Helper method to write employees to file
    private static void writeEmployeesToFile(List<Employee> employees) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(employees);
        }
    }
}
