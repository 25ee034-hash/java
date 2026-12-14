import java.util.Scanner;
public class Subtraction_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows:");
        int rows = sc.nextInt();
        System.out.println("Enter columns:");
        int columns = sc.nextInt();
        int[][] a = new int[rows][columns];
        int[][] b = new int[rows][columns];
        int[][] sub = new int[rows][columns];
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
                sub[i][j] = a[i][j] - b[i][j];
            }
        }
        System.out.println("Subtraction Result:");
        for(int i = 0;i < rows;i++) {
            for(int j = 0;j < columns;j++) {
                System.out.print(sub[i][j]+" ");
            }
            System.out.println();
        }
    }
}

