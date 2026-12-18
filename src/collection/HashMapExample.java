package collection;
import java.util.*;
import java.util.HashMap;
import java.util.Set;

public class HashMapExample {
    public static void main(String[] args) {
        HashMap<Integer, String> hm = new HashMap();
        hm.put(101,"Deepak");
        hm.put(102,"Swati");
        hm.put(103,"Kavel");
        hm.put(105,"Komal");

        System.out.println(hm);// {}
//        Set set = hm.entrySet();
//        System.out.println(set); //[]

        for (Map.Entry me : hm.entrySet()){
            System.out.println(me.getKey()+"->"+me.getValue());
        }
    }
}
// Initial Capacity 16