import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeManager manager = new EmployeeManager();

        while (true) {

            System.out.println("\n===== Employee Management =====");

            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by Name");
            System.out.println("5. Update Employee");
            System.out.println("6. Delete Employee");
            System.out.println("7. Employee Count");
            System.out.println("8. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name : ");
                    String name = sc.nextLine();

                    System.out.print("Department : ");
                    String dept = sc.nextLine();

                    System.out.print("Designation : ");
                    String desig = sc.nextLine();

                    System.out.print("Salary : ");
                    double salary = sc.nextDouble();

                    Employee emp = new Employee(id, name, dept, desig, salary);

                    manager.addEmployee(emp);

                    break;

                case 2:

                    manager.displayEmployees();

                    break;

                case 3:

                    System.out.print("Enter ID : ");

                    manager.searchById(sc.nextInt());

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter Name : ");

                    manager.searchByName(sc.nextLine());

                    break;

                case 5:

                    System.out.print("Employee ID : ");

                    int uid = sc.nextInt();

                    sc.nextLine();

                    System.out.print("New Name : ");
                    String uname = sc.nextLine();

                    System.out.print("Department : ");
                    String udept = sc.nextLine();

                    System.out.print("Designation : ");
                    String udesig = sc.nextLine();

                    System.out.print("Salary : ");
                    double usalary = sc.nextDouble();

                    manager.updateEmployee(uid, uname, udept, udesig, usalary);

                    break;

                case 6:

                    System.out.print("Employee ID : ");

                    manager.deleteEmployee(sc.nextInt());

                    break;

                case 7:

                    manager.employeeCount();

                    break;

                case 8:

                    System.out.println("Thank You!");

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}