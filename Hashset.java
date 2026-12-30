
import java.util.*;
public class Hashset {
    public static void main(String[] args) {
        HashSet<String> courses = new HashSet<>();
        Scanner sc = new Scanner(System.in);
        courses.add("Java");
        courses.add("Python");
        courses.add("C Programming");
        courses.add("Web Development");
        courses.add("Java");
        System.out.println("Available Courses:");
        System.out.println(courses);
        System.out.println("Enter course name to search:");
        String search = sc.nextLine();
        System.out.println(courses.contains(search));
        System.out.println("Enter course name to remove:");
        String remove = sc.nextLine();
        courses.remove(remove);
        System.out.println("Final Course List:");
        System.out.println(courses);
        System.out.println("Total Courses: " + courses.size());
        sc.close();
    }
}
