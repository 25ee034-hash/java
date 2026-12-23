import java.util.Scanner;
class Person {
    protected String name;
    protected int age;
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Student extends Person {
    private int rollNumber;
    private int mark1;
    private int mark2;
    private int mark3;
    public Student(String name, int age, int rollNumber, int mark1, int mark2, int mark3) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }
    public int calculateTotal() {
        return mark1 + mark2 + mark3;
    }
    public double calculateAverage() {
        return calculateTotal() / 3.0;
    }
    public String getGrade() {
        double avg = calculateAverage();
        if (avg >= 90) {
            return "A";
        } else if (avg >= 75) {
            return "B";
        } else if (avg >= 50) {
            return "C";
        } else {
            return "Fail";
        }
    }
    @Override
    public void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.printf("Average: %.2f%n", calculateAverage());
        System.out.println("Grade: " + getGrade());
    }
}
public class StudentAcademicSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine().trim();
        int age = scanner.nextInt();
        int rollNumber = scanner.nextInt();
        int mark1 = scanner.nextInt();
        int mark2 = scanner.nextInt();
        int mark3 = scanner.nextInt();
        Student student = new Student(name, age, rollNumber, mark1, mark2, mark3);
        student.displayDetails();
        scanner.close();
    }
}
