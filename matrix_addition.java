import java.util.Scanner;
public class matrix_addition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows:");
        int rows = sc.nextInt();
        System.out.println("Enter columns:");
        int columns = sc.nextInt();
        int[][] a = new int[rows][columns];
        int[][] b = new int[rows][columns];
        int[][] sum = new int[rows][columns];
        System.out.println("Enter first matrix:");
        for(int i = 0;i < rows;i++) {
            for(int j = 0;j < columns;j++) {
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter second matrix:");
        for(int i = 0;i < rows;i++) {
            for(int j = 0;j < columns;j++) {
                b[i][j] = sc.nextInt();
            }
        }
         for(int i = 0;i < rows;i++) {
            for(int j = 0;j < columns;j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("Addition Result:");
        for(int i = 0;i < rows;i++) {
            for(int j = 0;j < columns;j++) {
                System.out.print(sum[i][j]+" ");
            }
            System.out.println();
        }
    }
}
