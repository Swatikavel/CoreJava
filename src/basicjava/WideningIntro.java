package basicjava;

public class WideningIntro {
    public static void main (String[] args){
           byte b = 120;
           short result = b;
        // widening->Small--->Big

        System.out.println("Byte value:" +b);
        System.out.println("Short value:" +result);
    }
}
