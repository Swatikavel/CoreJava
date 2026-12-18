package stringimmutable;

public class ConcatenateTwoStrings {
   public static void main(String[] args) {
        String FirstWord = "Morning";
        String SecondWord = "Night";
        String result = FirstWord + SecondWord;
        System.out.println(result);
        String result1 = FirstWord.concat(SecondWord);
        System.out.println(result1);
    }
}
