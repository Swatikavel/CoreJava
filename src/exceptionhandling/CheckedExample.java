package exceptionhandling;
import java.io.FileReader;
import java.io.IOException;

public class CheckedExample {
   public static void main(String[] args) {
        try{
            FileReader reder = new FileReader("file.forloop");
            reder.close();
            System.out.println("File Opened Successfully");
        }
        catch (IOException e){
            System.out.println("File Operation Failed");
        }
    }
}
