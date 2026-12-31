import java.util.function.Function;
public class apply {
    public static void main(String[] args){
        Function<Integer, Integer> cal = number -> {
            int square = number * number;
            return square;
        };
        int result = calculate.apply(5);
        System.out.println("Square: "+result);
    }
}
