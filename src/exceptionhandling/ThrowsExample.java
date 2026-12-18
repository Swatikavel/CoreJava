package exceptionhandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ThrowsExample {
    public static void main(String[] args)throws FileNotFoundException{
method2();
    }
    public static void method2() throws FileNotFoundException{
        method1();
    }
    public static void method1()throws FileNotFoundException{
        try{
            FileReader fileReader = new FileReader("a.txt");
        }catch (FileNotFoundException e){
            System.out.println("File NOt Found");
            throw new FileNotFoundException("OOPS");
        }

    }
}
