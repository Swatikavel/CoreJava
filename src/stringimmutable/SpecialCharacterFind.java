package string_immutable;

public class SpecialCharacterFind {
    public static void main (String[] args){
        String x =" !Swa@%123";
        int Digit =0;
        char SpecialCharcount = 0;
        for (int i=0;i<x.length();i++) {
            char ch = x.charAt(i);
            if (Character.isDigit(ch)) {
                Digit++;
            } else if (!Character.isLetterOrDigit(ch)
                    && !Character.isWhitespace(ch)) {
                SpecialCharcount++;

            }
        }
        System.out.println("Special Character:" +SpecialCharcount);
        System.out.println("Digit:" +Digit);
    }
}


