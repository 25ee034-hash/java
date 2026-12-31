import java.io.*;
public class exeption {
    public static void main(String[] args) {
        try{
        FileReader file = new FileReader("text.txt");
        System.out.println("File Opened");
    }
    catch(IOException e){
        System.out.println("File not Found");
    }
}
}
