package collection;
import java.util.*;

public class MapDemo {
    public static void main(String[] args) {
        Map<String,Integer> m = new LinkedHashMap<>();
        m.put("apple",3);
        m.put("banana", 5);
        m.put("apple", 4);  // replace value
        m.putIfAbsent("banana", 100);
        m.computeIfAbsent("cherry",k->k.length()); // add if not present
m.merge("apple",10, Integer::sum); //Adds the old and new values.
m.computeIfPresent("banana", (k,v)->v*2);
        System.out.println(m);
        System.out.println(m.getOrDefault("kiwi",8)+ " "+m.containsKey("apple"));
       for(Map.Entry<String,Integer> e: m.entrySet())
           System.out.println(e.getKey()+"->"+e.getValue());
       m.entrySet().removeIf(e ->e.getValue()>8);  //- cherry remains because 6 is not greater than 8.
        System.out.println(m.keySet()+ " "+m.values());
        TreeMap<Integer,String> t = new TreeMap<>(Map.of(3,"c",1,"a",2,"b")); // sorted then print
        System.out.println(t +" " +t.firstKey()+ " "+t.higherKey(2));

    }
}
