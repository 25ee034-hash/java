class Student{
    String name;
    int age;
    String department;
    Student(){
        name = "ABC";
        age = 20;
        department = "CS";
    }
    Student(String n){
        name = n;
        age = 20;
        department = "CS";
    }  
    Student(String n, int a){
        name = n;
        age = a;
        department = "CS";
    }
    Student(String n, int a,String b){
        name = n;
        age = a;
        department = b;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(department);
    }
    public static void main(String[] args){
        Student s1 = new Student();
        Student s2 = new Student("Mohan");
        Student s3 = new Student("Mohan",19);
        Student s4 = new Student("MOHAN",19,"EEE");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
