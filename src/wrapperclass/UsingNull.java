package wrapperclass;

public class UsingNull {
    public static void main(String[] args) {
        int a= 10;
        Integer b = 20;
        Integer c =null;
Integer num = null;
int value = num; // Null Pointer Exception.
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(value);


    }
}
