import java.util.Scanner;
public class matrix_transpose {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows:");
        int rows = sc.nextInt();
        System.out.println("Enter columns:");
        int columns = sc.nextInt();
        int[][] arr = new int[rows][columns];
        System.out.println("Enter elements of array:");
        for(int i = 0;i < rows;i++) {
            for(int j = 0;j < columns;j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int[][] trans = new int[columns][rows];
        for(int i = 0;i < rows;i++) {
            for(int j = 0;j < columns;j++) {
                trans[j][i] = arr[i][j];
            }
        }
        System.out.println("Transpose Matrix:");
        for(int i = 0;i < columns;i++) {
            for(int j = 0;j < rows;j++) {
                System.out.print(trans[i][j]+" ");
            }
            System.out.println();
        }
    }
    
}
