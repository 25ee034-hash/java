interface add{
    int calculate(int a, int b);
}
public class addition {
    public static void main(String[] args){
        add a = (a,b) -> a+b;
        int result = a.add(10,5);
        System.out.println("Addition: "+result);
    } 
}
