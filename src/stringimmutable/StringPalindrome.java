package string_immutable;

public class StringPalindrome {
    public static void main (String[] args){
        String str = "level";
        String reverse ="";
        for (int i=str.length()-1;i>=0;i--) { // reverse String
            reverse = reverse + str.charAt(i);
        }
            if(str.equals(reverse)){
                System.out.println("Given String is Palindrome");
            }
            else {
                System.out.println("Given String is not Palindrome");
            }
        }
    }

