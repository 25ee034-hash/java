import java.util.function.BiFunction;
public class multiplication {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> mul = (a, b) -> {
            return a * b;
        };
        int result = mul.apply(10, 5);
        System.out.println("Multiplication: " + result);
    }
}