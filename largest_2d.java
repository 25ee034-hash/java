import java.util.Scanner;
public class largest_2d {
    public static void main(java.lang.String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows:");
        int rows = sc.nextInt();
        System.out.println("Enter columns:");
        int columns = sc.nextInt();
        int[][] arr = new int[rows][columns];
        for(int i = 0;i < rows;i++) {
            for(int j = 0;j < columns;j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int max = arr[0][0];
        for(int i = 0;i < rows;i++) {
            for(int j = 0;j < columns;j++) {
                if(arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
        }
        System.out.println("Largest Element = " +max);
    }
}
