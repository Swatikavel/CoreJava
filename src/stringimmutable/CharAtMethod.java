package stringimmutable;

public class CharAtMethod {
    public static void main(String[] args) {
        String h = "FullStack";
        System.out.println(h.charAt(3));
        System.out.println(h.charAt(8));

        String s = "Java";
        System.out.println(s.charAt(0));
        System.out.println(s.charAt(3));

        String a = "Swati";
        String b= "Kavel";
        System.out.println(a.concat(b));

        String d = "SWATi";
        String e = "swaTi";
        System.out.println(d.equalsIgnoreCase(e));

        String l = "Jain";
        String q = "Jain";
        if (l.compareTo(q)==0){
            System.out.println("Given String is equal");
        }
        else {
            System.out.println("Not Equal");
        }

        String r= " Ja va Prog gr amm  ing";
        System.out.println(r.replaceAll("\\s", ""));

        String t = " j a  va";
        int count = 0;
        for (int i=0;i<t.length();i++){
            if(t.charAt(i)==' '){
                count++;
            }
        }
        System.out.println("Number of spacec:" +count);
        String g = "JaVa";
         int upper=0;
         int lower =0;



    }
}

//Returns the character at a particular index.
