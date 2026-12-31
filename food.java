abstract class Food{
    String foodName;
    Food(String foodName){
        this.foodName = foodName;
    }
    abstract void prepareFood();
}
class Pizza extends Food{
    Pizza() {
        super("Pizza");
    }
    @Override
    void prepareFood(){
        System.out.println("Preparing: "+foodName);
        System.out.println("Adding cheese");
        System.out.println(foodName+"ready!");
    }
}
class Burger extends Food{
    Burger(){
        super("Burger");
    }
    @Override
    void prepareFood(){
        System.out.println("Preparing: "+foodName);
        System.out.println("Adding veggies");
        System.out.println(foodName+"ready!");
    }
}
public class food {
    public static void main(String[] args) {
        Food f1 = new Food();
        Food f2 = new food();
        f1.prepareFood();
        f2.prepareFood();
    }
}
