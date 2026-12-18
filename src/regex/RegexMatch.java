package regex;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexMatch {
    public static void main(String[] args) {
        Pattern p = Pattern.compile("geeks");
        Matcher m = p.matcher("geeksforgeeks.org");
        while (m.find()){
            System.out.println("Match: " + m.group());
            System.out.println("Start: " + m.start());
            System.out.println("End: " + m.end());

        }
    }
}
