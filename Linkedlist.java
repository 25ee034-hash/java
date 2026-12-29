
import java.util.*;
public class Linkedlist {
    public static void main(String[] args) {
        LinkedList<String> movies = new LinkedList<>();
        movies.add("Avengers");
        movies.add("Iron Man");
        movies.add("Spider-Man");
        movies.add("Batman");
        movies.add("Jumanji");
        System.out.println("Movie Collection: " + movies);
        movies.addFirst("Interstellar");
        System.out.println("After adding at beginning: " + movies);
        movies.addLast("Inception");
        System.out.println("After adding at end: " + movies);
        System.out.println("First Movie: " + movies.peek());
        System.out.println("Removed First Movie: " + movies.poll());
        movies.remove("Batman");
        System.out.println("After removing Batman: " + movies);
        String searchMovie = "Jumanji";
        System.out.println("Avengers present: "+movies.contains(Avengers));
        System.out.println("Total Movies: " + movies.size());
        System.out.println("Final Movie Collection: " + movies);
    }
}

