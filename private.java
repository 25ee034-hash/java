public class Student {
    private int marks = 90;
    public void displayMarks(){
        System.out.println("Student mark: "+marks);
    }
    public static void main(String[] args){
        Student s1 = new Student();
        s1.displayMarks();
    }
}
