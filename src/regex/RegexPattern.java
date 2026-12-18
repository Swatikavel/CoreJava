package regex;
import java.util.regex.Pattern;

public class RegexPattern {
    public static void main(String[] args) {
        System.out.println(Pattern.matches("geeks.*","geeksforgeeks"));
        System.out.println(Pattern.matches("geeks[0-9]+","geeks12s"));
    }
}
