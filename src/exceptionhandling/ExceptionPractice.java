package exceptionhandling;

public class ExceptionPractice {
    public static void main(String[] args) {
        int a = 10, b = 0;  // Arithmetic Exception Program.
        // int result = a/b;
        try {
            int result = a / b;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divided by Zero");
        }
        System.out.println("Program Executed Successfully");

        int[] arr = {10, 20, 30, 40, 50};  // ArrayIndexOutOfBounds Exception.
        try {
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
           System.out.println("Invalid Array Index");
        }

        String name = null;  // NullPointer Exception
        try {
            System.out.println(name.length());
        } catch (NullPointerException e) {
            System.out.println("String value is null");;
        }
        String value ="Java123";  // NumberFormat Exception
        try {
            int num = Integer.parseInt(value);
            System.out.println(num);
        } catch (NumberFormatException e){
            System.out.println("Invalid number format");
        }
        }
    }

