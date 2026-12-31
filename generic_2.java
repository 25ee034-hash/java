public class generic_2 {
    public static <T , U> void display(T name, U mark){
        System.out.println("Student name: "+name);
        System.out.println("Student Mark: "+mark);
    }
    public static void main(String[] args){
        display("AAA",90);
        display("ABC",85);
    }
}
