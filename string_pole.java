public class string_pole {
    public static void main(String[] args) {
        
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");
        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        String name = "Java";
        name.concat("Programming");
        System.out.println(name);
        name = name.concat("Programming");
        System.out.println(name);
        System.out.println(name.length());
        System.out.println(name.charAt(1));
    }
}
