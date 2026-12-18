package basicjava.array;

public class ArrayCopyDemo {
    public static void main(String[] args) {
        String[]copyFrom={"Affogato", "Americano", "Cappuccino", "Corretto", "Cortado",
                "Doppio", "Espresso", "Frappucino", "Freddo", "Lungo", "Macchiato",
                "Marocchino", "Ristretto"};
       //String[]copyTo=new String[7];
        // Both are usable.
        String[]copyTo=java.util.Arrays.copyOfRange(copyFrom,2,9);

        System.arraycopy(copyFrom ,2,copyTo,0,7);
        for(String Coffee: copyTo){
         //   java.util.Arrays.stream(copyTo).map(coffee -> coffee + " ").forEach(System.out::print);

           System.out.println(Coffee+ " ");
        }
    }
}
