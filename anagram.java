
import java.util.Scanner;
public class anagram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first string:");
        String s = sc.nextLine();
        System.out.println("Enter second string:");
        String t = sc.nextLine();
        int n = s.length();
        int a = t.length();
        if (a != n) {
            System.out.println("Not Anagram");
            return;
        }
        int[] count = new int[26];
        for (int i = 0; i < n; i++) {
            count[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < a; i++) {
            count[t.charAt(i) - 'a']--;
        }
        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                System.out.println("Not Anagram");
                return;
            }
        }
        System.out.println("Anagram");
        sc.close();
    }
}
