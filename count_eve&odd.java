import java.util.Scanner;
class count_eve_odd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        int count_eve = 0;
        int count_odd = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if(arr[i]%2==0){
                count_eve++;
            }
            else{
                count_odd++;
            }
        }
        System.out.println("no.of even number: "+count_eve);
        System.out.println("no.of odd numbers: "+count_odd);
    }
}
