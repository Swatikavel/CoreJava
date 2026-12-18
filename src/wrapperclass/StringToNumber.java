package wrapperclass;

public class StringToNumber {
    public static void main(String[] args) {
        String s1 = "100";
        String s2= "25.34";
        String s3 ="abc";

        int a = Integer.parseInt(s1);
        double b = Double.parseDouble(s2);
       // Integer c = Integer.parseInt(s3);
        System.out.println(a);
        System.out.println(b);
       // System.out.println(c);
        try {
            Integer c = Integer.parseInt(s3);
        }catch (NumberFormatException e){
            System.out.println("Invalid Integer Format");
        }
    }
}
