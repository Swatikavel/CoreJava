package wrapperclass;

public class WrapperImmutable {
    public static void main(String[] args) {
        Integer a = 10;
         a =20;
        System.out.println(a);
        Integer b = 100;
        Integer c =100;
        System.out.println(b==c);
        System.out.println(b.equals(c));
    }
}
//Does this mean the object changed? No. The variable a now refers to a different Integer value; the original object was not modified.