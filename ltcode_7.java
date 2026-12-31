import java.util.Scanner;
public class ltcode_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int x = sc.nextInt();
        int rev = 0;
        while(x != 0) {
            int digit = x % 10;
            if (rev > Integer.MAX_VALUE /10 || rev < Integer.MIN_VALUE /10) {
                rev = 0;
                break;
            }
            if (rev == Integer.MAX_VALUE /10 && digit > 7) {
                rev = 0;
                break;
            }
            if (rev == Integer.MIN_VALUE /10 && digit < -8) {
                rev = 0;
                break;
            }
            rev = rev*10 + digit;
            x = x / 10;
        }
        System.out.println(rev);
    }
}
