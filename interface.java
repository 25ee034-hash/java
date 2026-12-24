
interface Student {
    void study();
}
interface Employee {
    void work();
}
class Person implements Student, Employee {
    String name;
    String college;
    String job;
    Person(String name, String college, String job) {
        this.name = name;
        this.college = college;
        this.job = job;
    }
    public void study() {
        System.out.println(name + " is studying at " + college);
    }
    public void work() {
        System.out.println(name + " is working as a " + job);
    }
}
public class interFace {
    public static void main(String[] args) {
        Person p = new Person("Mohan", "NGP Engineering College", "Part-time Developer");
        p.study();
        p.work();
    }
}
