package string_immutable;

import java.sql.SQLOutput;
import java.util.Arrays;

public class SplitString {
    static void main() {
        String name = "Apple , Banana, CusturdApple";
       // String[] Fruits = name.split(",");
       // for (String Fruit : Fruits) {
           // System.out.println(Fruit);

//        }
       // System.out.println(Arrays.toString(Fruits));
        System.out.println(name.split(","));
    }

}
