import java.util.Scanner;

public class condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your mark:");
        int mark = sc.nextInt();
        String result = (mark >= 35) ? "Pass" : "Fail";
        System.out.println(result);
    }
}
