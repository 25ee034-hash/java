class Student{
    void calculateTotal(double m1, double m2, double m3) {
        double total = m1 + m2 + m3;
        double average = total / 3.0;
        System.out.println("Total: "+total);
        System.out.println("Average: "+average);
    }
    void calculateTotal(double m1, double m2, double m3, double m4, double m5) {
        double total = m1 + m2 + m3 + m4 + m5;
        double average = total / 5.0;
        System.out.println("Total: "+total);
        System.out.println("Average: "+average);
    }
    void calculateTotal(double m1, double m2, double m3, double m4) {
        double total = m1 + m2 + m3 + m4;
        double average = total / 4.0;
        System.out.println("Total: "+total);
        System.out.println("Average: "+average);
    }
}
public class StudentMarksCalculator {
    public static void main(String[] args) {
        Student d = new Student();
        d.calculateTotal(85, 90, 78);
        d.calculateTotal(88, 92, 79, 95, 84);
        d.calculateTotal(76, 82, 91, 87);
    }
}
