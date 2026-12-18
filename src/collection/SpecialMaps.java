package collection;
import java.util.*;

public class SpecialMaps {
   enum Day{Monday, Tuesday,Saturday,Sunday}

    public static void main(String[] args) {
       Map<Day,String>plan = new EnumMap<>(Day.class);
        plan.put(Day.Saturday,"Rest");
        plan.put(Day.Monday,"Work");
        System.out.println(plan);  // follows enum order
        System.out.println(EnumSet.range(Day.Saturday,Day.Sunday));
        String first = new String("key"),second = new String("key");
        Map<String, Integer> normal = new HashMap<>();
        Map <String, Integer> identify = new IdentityHashMap<>();
        normal.put(first,1); normal.put(second,2);
        identify.put(first,1); identify.put(second,2);
        System.out.println(normal.size()+ " "+ identify.size());


//        Map<Object, String> weak = new WeakHashMap<>();
//        Object key = new Object();
//        weak.put(key, "temporary data");
//        key = null;
//        System.out.println(weak);
        // the entry may disappear after a later garbage collection

    }
}
