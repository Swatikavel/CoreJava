package exceptionhandling;

public class MultiCatch {
    public static void main(String[] args) {
        try{
            int a = 100/0;
        } catch (ArithmeticException|NullPointerException e) {
            System.out.println("Exception:" + e);        }
    }
}
