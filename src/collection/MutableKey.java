package collection;
import java.util.*;

public class MutableKey {
    public static void main(String[] args) {
        List<String> key = new ArrayList<>(List.of("a"));
        Map<List<String>,String> m =new HashMap<>();
        m.put(key,"value");
        key.add("b");
        System.out.println(m.get(key)+ " "+m.size());
    }
}
