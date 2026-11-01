package string_immutable;

public class DuplicateChar {
    public static void main(String[] args) {
        String str = "Programming";
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                if (ch == str.charAt(j)) {
                    count++;
                }
            }
            if (count > 1) {
                boolean alreadyPrinted = false;
                for (int k = 0; k < i; k++) {
                    if (str.charAt(k) == ch) {
                        alreadyPrinted = true;
                        break;
                    }
                }

                if (!alreadyPrinted) {
                    System.out.println(ch + " = " + count);
                }
            }
        }
    }
}
