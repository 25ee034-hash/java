import java.util.Scanner;
class InvalidMarkException extends Exception {
    InvalidMarkException(String message) {
        super(message);
    }
}
public class marks_exception {
    static void checkMarks(int marks) throws InvalidMarkException {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarkException("Invalid Marks! Enter marks between 0 and 100");
        }
        else if (marks >= 40) {
            System.out.println("Student Passed");
        }
        else {
            System.out.println("Student Failed");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Student Marks:");
        int marks = sc.nextInt();
        try {
            checkMarks(marks);
        }
        catch (InvalidMarkException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
}
