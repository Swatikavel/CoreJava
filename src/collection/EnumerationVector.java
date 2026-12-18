package collection;
import java.util.*;

public class EnumerationVector {
    public static void main(String[] args) {
        Vector v = new Vector();
        v.add(10);
        v.add("Swati");
        v.add(1.34);
        Enumeration  e = v.elements();
        while (e.hasMoreElements()){
            System.out.println(e.nextElement());
        }
    }

}
// Enumeration use with only vector and stack.
//used only read operations.
//retrieve only forwa
//
// rd direction