package exceptionhandling;

public class NestedTryCatch {
    public static void main(String[] args) {
        try {
            System.out.println("Outer try started");
            try {
                int a = 100 / 0;
            } catch (ArithmeticException e) {
                System.out.println("Inner Exception Handled");
            }
            int[] arr = {10, 20};
            System.out.println(arr[5]);
        }
    catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Outer Exception Handled");
    }
}
}

