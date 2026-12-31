public class area {
    static int calculateArea(int length, int breadth){
        return length * breadth;
    }
    public static void main(String[] args){
        int length = 10;
        int breadth = 10;
        int area = calculateArea(length,breadth);
        System.out.println(area);
    }
}
