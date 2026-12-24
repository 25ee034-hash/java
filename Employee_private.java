class Employee {
    protected String name;
    protected double baseSalary;
    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }
    double calculateSalary() {
        return baseSalary;
    }
}
public class Employee_private {
    public static void main(String[] args) {
        Employee e = new Employee("Mohan", 25000);
        System.out.println("Employee Name: " + e.name);
        System.out.println("Base Salary: " + e.calculateSalary());
    }
}
