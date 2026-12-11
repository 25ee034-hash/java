import java.util.Scanner;

public class amstrong_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int num = sc.nextInt();
        boolean isamstrong = true;
        int original = num;
        int count = 0;
        int sum = 0;
        int temp = num;
        while(temp != 0) {
            temp /= 10;
            count++;
        }
        while(num != 0) {
            int last_digit = num % 10;
            sum = sum + (int)Math.pow(last_digit, count);
            num /= 10;
        }
        if (sum == original) {
            System.out.println("Armstrong number");
        }
        else {
            System.out.println("Not Armstrong number");
        }            
        }
    }
