package collection;
import java.util.*;

public class Utility {
    public static void main(String[] args) {
        List<Integer> l = new ArrayList<>(List.of(3,1,2,3));
        Collections.sort(l); // after sort 1 2 3 3
        System.out.println(l + " "+Collections.binarySearch(l,2)); // 2 at index 1
        Collections.reverse(l); //3 3 2 1 (Collection Max 3) (Collections frequency-> how many times 3 appears =2)
        System.out.println(l +" "+ Collections.max(l)+ " "+ Collections.frequency(l,3));
        Collections.swap(l ,0, 3);
        System.out.println(l);
        List<Integer> view = Collections.unmodifiableList(l); // read only view
        List<Integer>copy = List.copyOf(l); // true copy 10+
        l.add(9);
        System.out.println(view + " " +copy);
        try{copy.add(1);}
        catch (UnsupportedOperationException e){
            System.out.println("Immutable");
        }
    }
}
