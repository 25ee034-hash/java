public class generic_method {
    public static <T> void display(T value){
        System.out.println("Value: "+value);
    }
    public static void main(String[] args){
        display(100);
        display("Java program");
        display(45.37);
        display('A');
    }
}
