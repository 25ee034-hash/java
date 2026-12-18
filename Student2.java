public class Student {
    String name;
    int roll;
    int mark;
    void display() {
        System.out.println("Student name: "+name);
        System.out.println("roll number: "+roll);
        System.out.println("mark: "+mark);
    }
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Mohan";
        s1.roll = 34;
        s1.mark = 76;
        s1.display();
        Student s2 = new Student();
        s2.name = "Sam";
        s2.roll = 21;
        s2.mark = 88;
        s2.display();
    }
}