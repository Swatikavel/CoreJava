package ExceptionHandling;

public class ThrowExample {
    public static void main (String[] args){
        int age = 15;
        try{
            if(age<18){
                throw new IllegalArgumentException(
                        "Age Must be 18 or above"
                );
            }
            System.out.println("Eligible");
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
