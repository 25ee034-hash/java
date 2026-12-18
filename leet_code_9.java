import java.util.Scanner;
public class leet_code_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int x = sc.nextInt();
        int original = x;
        int rev = 0;
        if (x < 0) {
            System.out.println("Not palindrom");
            return;
        }
        while(x!=0) {
            int last_digit=x%10;
            rev=(rev*10)+last_digit;
            x/=10;
        }
        if (rev == original) {
            System.out.println("Palindrom");
        }
        else {
            System.out.println("Not palindrom");
        }
    }
}
