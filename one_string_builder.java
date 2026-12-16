public class one_string_builder {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" world");
        System.out.println(sb);
        sb.insert(2,"XX");
        System.out.println(sb);
        sb.delete(3,7);
        System.out.println(sb);
        sb.deleteCharAt(1);
        System.out.println(sb);
        sb.replace(6,10,"world");
        System.out.println(sb);
        sb.reverse();
        System.out.println(sb);
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        sb.setCharAt(1,'a');
        System.out.println(sb);
    }
}

