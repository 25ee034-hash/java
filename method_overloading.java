public class method_overloading {
    static int sub(int a, int b){
        return a - b;
    }
    static int sub(int a,int b,int c){
        return a - b - c;
    }
    static double sub(double a, double b){
        return a - b;
    }
    public static void main(String[] args){
        System.out.println(sub(20,10));
        System.out.println(sub(20,10,5));
        System.out.println(sub(20.5,10.45));
    }
}
