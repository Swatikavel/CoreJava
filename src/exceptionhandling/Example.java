package exceptionhandling;

public class Example {
   public static void main(String[] args) {
        int a=10, b=0;
//        int c=a/b;
//        System.out.println(c);
//        System.out.println("Program");
        try{
            int c=a/b;
            System.out.println(c);
        }
          catch (ArithmeticException e){
           System.out.println("Cannot Divided by Zero");
             // Logger.errors("Cannot Divided by Zero");
              //Logger.error(e);
        }
        System.out.println("Program");
    }
}
