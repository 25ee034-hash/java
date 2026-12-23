class poly {
    int add(int a, int b) {
        return a + b;
    }
    int add(int a, int b, int c) {
        return a + b + c;
    }
    double add(double a, double b) {
        return a + b;
    }
    double add(int a, double b) {
        return a + b;
    }
    double add(double b, int a) {
        return b + a;
    }
}
public class method_overlloading {
    public static void main(String[] args) {
        poly s = new poly();
        System.out.println(s.add(2, 3));
        System.out.println(s.add(2, 3, 4));     
        System.out.println(s.add(2.5, 3.5));     
        System.out.println(s.add(2, 3.5));       
        System.out.println(s.add(2.5, 3));   
    }
}
