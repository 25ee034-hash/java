import java.util.Scanner;

public class leetcode_2520{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int original = num;
        int count = 0;
        while(num > 0) {
            int last_digit = num % 10;
            if(original % last_digit == 0) {
                count++;
            }
            num = num / 10;
        }
        System.out.println(count);
    }
}