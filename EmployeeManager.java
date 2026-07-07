import java.util.ArrayList;
import java.util.Iterator;

public class EmployeeManager {

    private ArrayList<Employee> employees = new ArrayList<>();

    // Add Employee
    public void addEmployee(Employee emp) {

        for (Employee e : employees) {
            if (e.getId() == emp.getId()) {
                System.out.println("Employee ID already exists!");
                return;
            }
        }

        employees.add(emp);
        System.out.println("Employee Added Successfully.");
    }

    // Display All
    public void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No Employees Found.");
            return;
        }

        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    // Search by ID
    public void searchById(int id) {

        for (Employee e : employees) {
            if (e.getId() == id) {
                System.out.println(e);
                return;
            }
        }

        System.out.println("Employee Not Found.");
    }

    // Search by Name
    public void searchByName(String name) {

        boolean found = false;

        for (Employee e : employees) {
            if (e.getName().equalsIgnoreCase(name)) {
                System.out.println(e);
                found = true;
            }
        }

        if (!found)
            System.out.println("Employee Not Found.");
    }

    // Update Employee
    public void updateEmployee(int id, String name,
                               String dept,
                               String desig,
                               double salary) {

        for (Employee e : employees) {

            if (e.getId() == id) {

                e.setName(name);
                e.setDepartment(dept);
                e.setDesignation(desig);
                e.setSalary(salary);

                System.out.println("Employee Updated.");
                return;
            }
        }

        System.out.println("Employee Not Found.");
    }

    // Delete Employee
    public void deleteEmployee(int id) {

        Iterator<Employee> iterator = employees.iterator();

        while (iterator.hasNext()) {

            Employee e = iterator.next();

            if (e.getId() == id) {

                iterator.remove();

                System.out.println("Employee Deleted.");
                return;
            }
        }

        System.out.println("Employee Not Found.");
    }

    // Count
    public void employeeCount() {

        System.out.println("Total Employees : " + employees.size());
    }

}