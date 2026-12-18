package stringimmutable;
import java.util.Scanner;

public class SimplePalindrome {
    public static void main(String[] args) {
        String s, str = "";
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String that you want to Check");
        s = sc.nextLine();

        // Find the length of string using length() method of String class.
        int l = s.length();
        // Loop to get the reverse of string using charAt() method of String class.
        for (int i = l - 1; i >= 0; i--) {
            str = str + s.charAt(i);
        }
        // Condition to check whether two strings are equal and display the message.
        if (s.equalsIgnoreCase(str))
            System.out.println("String " + str + " is palindrome.");
        else
            System.out.println("String " + str + " is not palindrome.");

    }
}