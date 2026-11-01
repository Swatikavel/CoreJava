package ExceptionHandling;

public class TryCatchBlock {
    static void main() {
        int a = 100, b = 0;
        try {
            int c  = a / b;
            System.out.println(c);
        } catch (Throwable e)
        {
            //e.printStackTrace();
           // System.out.println(e.toString());
            System.out.println(e.getMessage());
        }
        System.out.println("Program Continue");
    }
}