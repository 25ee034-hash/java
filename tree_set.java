import java.util.*;
public class tree_set {
    public static void main(String[] args) {
        TreeSet<Integer> prices = new TreeSet<>();
        prices.add(500);
        prices.add(200);
        prices.add(800);
        prices.add(100);
        prices.add(600);
        prices.add(300);
        System.out.println("Prices in Ascending Order:");
        System.out.println(prices);
        System.out.println("Prices in Descending Order:");
        System.out.println(prices.descendingSet());
        System.out.println("Smallest Price: " + prices.first());
        System.out.println("Largest Price: " + prices.last());
    }
}

