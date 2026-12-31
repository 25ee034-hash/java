
class Employee {
    int emp_id;
    String name;
    int salary;
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + emp_id);
        System.out.println("Salary: " + salary);
        System.out.println("----------------");
    }
}
class Developer extends Employee {
}
class Manager extends Employee {
}
public class Employee_inheritance {
    public static void main(String[] args) {
        Developer s = new Developer();
        Manager t = new Manager();
        s.name = "Mohan";
        s.emp_id = 38465;
        s.salary = 5000;
        t.name = "MOHAN";
        t.emp_id = 387464;
        t.salary = 6000;
        s.displayDetails();
        t.displayDetails();
    }
}
