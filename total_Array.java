
import java.util.*;
public class total_Array {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(80);
        marks.add(90);
        marks.add(70);
        marks.add(60);
        marks.add(67);
        int total = 0;
        for (int mark : marks) {
            total = total + mark;
        }
        System.out.println("Student marks: " + marks);
        System.out.println("Total marks: " + total);
    }
}

