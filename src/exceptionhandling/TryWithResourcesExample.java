package exceptionhandling;

import java.io.FileReader;
import java.io.IOException;

public class TryWithResourcesExample {
    public static void main(String[] args) {

        try (FileReader reader = new FileReader("data.txt")) {

            System.out.println("File opened successfully");

        }
        catch (IOException e) {
            System.out.println("File operation failed");
        }
    }
}
