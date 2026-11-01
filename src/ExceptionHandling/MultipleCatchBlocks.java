package ExceptionHandling;

public class MultipleCatchBlocks {
        public static void main(String[] args) {
            try {
                int[] arr = {10, 20, 30};
                System.out.println("Hi");
                int result = 10 / 0;
               // System.out.println(arr[5]);
            } catch (ArithmeticException e) {
                System.out.println("Arithmetic problem");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Array index problem");
            }

            System.out.println("End of program");
        }
    }

