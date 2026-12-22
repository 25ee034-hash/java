class fruit{
    void display(){
        System.out,println("I like fruits");
    }
}
class juice extends fruit{
    void drink(){
        System.out.println("juice made upto fruit");
    }
}
class icecream extends fruit{
    void eat(){
        System.out.println("Icecream have various fruit flavors");
    }
}
public class hierartical_inherit{
    public static void main(String[] args){
        icecream i = new icecream();
        i.display();
        i.drink();
        i.eat();
    }
}