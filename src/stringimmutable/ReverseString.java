package stringimmutable;

public class ReverseString {
    public static void main(String[] args) {
       String original = "Java";
//        String reversed = new StringBuilder(original).reverse().toString();
//        System.out.println(reversed);
        for(int i=original.length()-1;i>=0;i-- ){
            System.out.println(original.charAt(i));
        }
    }
}
//To reverse a string in Java, use ‘StringBuilder’ or loops.
