package exceptionhandling;

public class FinallyBlock {
    public static void main(String[] args) {
        try{
            int a=100, b=0,c;
            c=a/b;
            System.out.println(c);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception Handled");
        }
        finally {
            System.out.println("Finally Block Executed");
        }
    }
    }
//if Exception does not occur in try block then catch block does not execute direct finally block executed