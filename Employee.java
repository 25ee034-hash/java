class Employee {
    private int salary = 3000;
    int age = 20;
    protected String dept = "IT";
    public String name = "ABC";
    public void displayDetails(){
        System.out.println(salary);
        System.out.println(age);
        System.out.println(dept);
        System.out.println(name);
    }
    public static void main(String[] args){
        Employee e = new Employee();
        e.displayDetails();
        System.out.println("Name: "+e.name);
        System.out.println("Age: "+e.age);
        System.out.println("Department: "+e.dept);
    }
}
