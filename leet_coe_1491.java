import java.util.Scanner;
public class leet_coe_1491 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of employes:");
        int n = sc.nextInt();
        int[] salary = new int[n];
        System.out.println("Enter the salary of employees:");
        for (int i = 0; i < n; i++) {
            salary[i] = sc.nextInt();
        }
        int min = salary[0];
        int max = salary[0];
        int sum = 0;
        int avg;
        for (int i = 0; i < n; i++) {
            sum +=  salary[i];
            if (min < salary[i]) {
                min = salary[i];
            }
            if (max > salary[i]) {
                max = salary[i];
            }
        }
        avg = ((sum - min - max)/(n-2));
        sc.close();
        System.out.println("Average Salary Excluding the Minimum and Maximum Salary is: " + avg);
    }
}
