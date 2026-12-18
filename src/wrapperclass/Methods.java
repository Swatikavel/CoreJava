package wrapperclass;

public class Methods {
    public static void main(String[] args) {
        String str = "100";
       // int b = Integer.parseInt(str);
        Integer c = Integer.valueOf(str);
      //  System.out.println(b);
        System.out.println(c);

        // Convert Integer into String
        Integer num = 100;
        String st = num.toString();
        System.out.println(st);
    }
}
