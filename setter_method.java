
class Student {
    private String name;
    private int marks;
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setMarks(int marks) {
        if (marks > 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid Marks");
        }
    }
    public int getMarks() {
        return marks;
    }
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("ABC");
        s.setMarks(90);
        System.out.println("Student Name: " + s.getName());
        System.out.println("Student Marks: " + s.getMarks());
    }
}
