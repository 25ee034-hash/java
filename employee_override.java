class employee{
    void bonus(double salary){
        System.out.println("Bonus:" + salary);
    }
}
class manager extends employee{
    @Override
    void bonus(double salary){
        double bonus = salary*0.15;
        System.out.println("Bonus:" + bonus);
    }
}
public class employee_override{
    public static void main(String[] args){
        manager m = new manager();
        m.bonus(50000);
    }
}