import java.util.Scanner;
public class leet_code_387 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String s = sc.nextLine();
        int n = s.length();
        int[] count = new int[26];
        for(int i = 0;i < n;i++) {
            count[s.charAt(i)-'a']++;
        }
        for(int i = 0;i < n;i++) {
            if(count[s.charAt(i)-'a'] == 1) {
                System.out.println("First Unique Character in the given String is in the position of "+i);
                break;
            }
            else{
                System.out.println("-1");
            }
        }
}
}
