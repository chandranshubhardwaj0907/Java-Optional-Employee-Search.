import java.util.*;
import java.util.Optional;

class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}

public class Main {

    // Step 2: Employee lookup method
    static Optional<Employee> findEmployeeById(
            List<Employee> employees, int id) {

        return employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst();
    }

    // Step 3: Main method
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Rahul", 50000),
            new Employee(2, "Aman", 60000),
            new Employee(3, "Priya", 70000)
        );

        Optional<Employee> emp = findEmployeeById(employees, 1);

        String name = emp.map(e -> e.getName())
                         .orElse("Not found");

        System.out.println(name);

        String result = emp.map(e ->
            "Employee Name: " + e.getName()
            + ", Salary: " + e.getSalary()
        ).orElse("Employee not found");

        System.out.println(result);
    }
}
