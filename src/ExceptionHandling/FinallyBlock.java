package ExceptionHandling;

public class FinallyBlock {
    static void main() {
        try{
            int a=100, b=2,c;
            c=a/b;
            System.out.println(c);
        }
        catch (Exception e) {
            System.out.println(e);
        }
        finally {
            System.out.println("I am in Finally Block");
        }
    }
}
//if Exception does not occur in try block then catch block does not execute direct finally block executed