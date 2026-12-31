class Student {
    String name = "ABC";
    void display(){
        System.out.println(name);
    }
    void show(Student s){
        s.display();
    }
    void callDisplay(){
        show(this);
    }
    public static void main(String[] args){
        Student s1 = new Student();
        s1.callDisplay();
    }
}
