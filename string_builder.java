public class string_builder {
    public static void main(String[] args){
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" world");
        System.out.println(sb);
        StringBuilder s = new StringBuilder("Hello");
        s.insert(2,"XX");
        System.out.println(s);
        StringBuilder a = new StringBuilder("Programming");
        a.delete(3,7);
        System.out.println(a);
        StringBuilder b = new StringBuilder("Programming");
        b.deleteCharAt(1);
        System.out.println(b);
        StringBuilder c = new StringBuilder("Hello Java");
        c.replace(6,10,"world");
        System.out.println(c);
        StringBuilder d = new StringBuilder("Hello Java");
        d.reverse();
        System.out.println(d);
        StringBuilder e = new StringBuilder("Java");
        System.out.println(e.length());
        StringBuilder f = new StringBuilder();
        System.out.println(f.capacity());
        System.out.println(e.capacity());
        StringBuilder h = new StringBuilder("Jpva");
        h.setCharAt(1,'a');
        System.out.println(h);
    }
}
