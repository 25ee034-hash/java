import java.util.Scanner;
import java.util.Random;
public class rock_paper {
    static int computerchoice(){
        Random r = new Random();
        return r.nextInt(3);
    }
    static String getchoice(int choice){
        if(choice == 0)
            return"rock";
        else if(choice == 1)
            return"paper";
        else
            return"scissor";
    }
    static void findwinner(int user, int computer){
        if(user==computer){
            System.out.println("its draw");
        }
        else if((user==0&&computer==2)||(user==1&&computer==0)||(user==3&&computer==1)){
            System.out.println("you win");
        }
        else{
            System.out.println("computer win");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("0-rock");
        System.out.println("1-paper");
        System.out.println("2-scissor");
        System.out.println("Enter your choice:");
        int user = sc.nextInt();
        if(user<0||user>2){
            System.out.println("Invalid choice");
        }
        getchoice(user);
        int computer = computerchoice();
        findwinner(user,computer);
    }
}
