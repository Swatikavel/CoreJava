package stringimmutable;

public class ReplaceChar {
    public static void main(String[] args) {
        String r = "She is a Leader";
        String Updated = r.replace("is", "was");
        String replacechars = r.replace('a', 's');
        System.out.println(replacechars);
        //To replace characters in a string, use the .replace() method.
    }
}
