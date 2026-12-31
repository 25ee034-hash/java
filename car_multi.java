interface GPS{
    void navigate();
}
interface MusicPlayer{
    void playMusic();
}
class Car implements GPS,MusicPlayer{
    public void navigate(){
        System.out.println("GPS Navigation started");
    }
    public void playMusic(){
        System.out.println("Music Started");
    }
}
public class car_multi {
    public static void main(String[] args) {
        Car c = new Car();
        c.navigate();
        c.playMusic();
    }
}
