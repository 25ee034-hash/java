class Student {
    String name;
    int age;
    Student(String name, int age){
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println(name);
        System.out.println(age);
    }
    public static void main(String[] args){
        Student s1 = new Student("abc",20);
        s1.display();
    }
}
