public class replace {
    public static void main(String[] args) {
        String str = "Python Java Java";
        String result = str.replace("Java", "Python");
        String a = str.replaceAll("Java", "Python");
        String b = str.replaceFirst("Java", "Python");
        System.out.println(result);
        System.out.println(a);
        System.out.println(b);
    }
}
