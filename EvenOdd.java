public class EvenOdd {
    static void check(int num) {
        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }
    }
    public static void main(String[] args) {
        check(7);
        check(8);
    }
}