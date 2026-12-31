import java.util.Scanner;
class Employee {
    protected String name;
    protected int employeeId;
    protected double salary;
    public Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }
}
class Manager extends Employee {
    private double bonus;
    public Manager(String name, int employeeId, double salary, double bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }
    public double calculateTotalSalary() {
        return salary + bonus;
    }
    public void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Basic Salary: " + formatNumber(salary));
        System.out.println("Bonus: " + formatNumber(bonus));
        System.out.println("Total Salary: " + formatNumber(calculateTotalSalary()));
    }
    private String formatNumber(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
public class EmployeeSalarySystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine().trim();
        int employeeId = scanner.nextInt();
        double salary = scanner.nextDouble();
        double bonus = scanner.nextDouble();
        Manager manager = new Manager(name, employeeId, salary, bonus);
        manager.displayDetails();
        scanner.close();
    }
}

