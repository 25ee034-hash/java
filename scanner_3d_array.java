import java.util.Scanner;
public class scanner_3d_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter section:");
        int sec = sc.nextInt();
        System.out.println("Enter rows:");
        int rows = sc.nextInt();
        System.out.println("Enter columns:");
        int columns = sc.nextInt();
        int[][][] arr = new int[sec][rows][columns];
        System.out.println("Enter array elements:");
        for(int i = 0;i < sec;i++) {
            for(int j = 0;j < rows;j++) {
                for(int k = 0;k < columns;k++) {
                    arr[i][j][k] = sc.nextInt();
                }
            }
            System.out.println("Enter next block:");
        }
        System.out.println("3D array");
        for(int i = 0;i < sec;i++) {
            for(int j = 0;j < rows;j++) {
                for(int k = 0;k < columns;k++) {
                    System.out.print(arr[i][j][k]+" ");
                }
                System.out.println();
            }
            System.out.println("Next block:");
        }
        sc.close();
    }
}
