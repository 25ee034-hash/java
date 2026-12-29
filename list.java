import java.util.*;
public class list {
    public static void main(String[] args) {
        ArrayList<String> shopping = new ArrayList<>();
        shopping.add("Milk");
        shopping.add("Bread");
        shopping.add("Eggs");
        shopping.add("Rice");
        shopping.add("Sugar");
        shopping.add("Oil");
        System.out.println("Shopping List: " + shopping);
        shopping.set(1, "Butter");
        System.out.println("After updating 2nd item: " + shopping);
        System.out.println("5th element exists: " + shopping.contains(shopping.get(4)));
        shopping.remove(3);
        System.out.println("Final Shopping List: " + shopping);
    }
}