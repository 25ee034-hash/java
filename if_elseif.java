import java.util.Scanner;

public class if_elseif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your mark:");
        int mark = sc.nextInt();
        if (mark >= 90 && mark <= 100) {
            System.out.println("Your grade is A");
        } else if (mark >= 80 && mark < 90) {
            System.out.println("Your grade is B");
        } else if (mark >= 70 && mark < 80) {
            System.out.println("Your grade is C");
        } else if (mark >= 60 && mark < 70) {
            System.out.println("Your grade is D");
        } else if (mark >= 0 && mark < 60) {
            System.out.println("Your grade is F");
        } else {
            System.out.println("Invalid mark entered.");
        }
    }
}
