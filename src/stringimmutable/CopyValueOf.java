package stringimmutable;

public class CopyValueOf {
   public static void main(String[] args) {
        char arr [] = {'j','a','v','a'}; // Create a Char Arr.
        // convert char arr into String.
        String str = String.copyValueOf(arr);
        System.out.println(str);

    }
}
//It creates a String from a char[] array.