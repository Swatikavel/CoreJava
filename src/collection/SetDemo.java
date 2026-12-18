package collection;
import java.util.*;

public class SetDemo {
    public static void main(String[] args) {
        List<Integer> data = List.of(50,10,40,10,20);
        System.out.println(new LinkedHashSet<>(data));// remove duplicate
        TreeSet<Integer> t = new TreeSet<>(data); // sorted elements
        System.out.println(t + " first=" + t.first() + " Last=" + t.last()); // print first and last element
        System.out.println("floor(25)=" + t.floor(25)+ " celling(25)=" + t.ceiling(25));
        System.out.println(t.headSet(40)+ " " +t.tailSet(40)+ " "+t.descendingSet());
    Set<Integer> a= new TreeSet<>(Set.of(1,2,3)),b=Set.of(2,3,4); // create 2 sets
    a.retainAll(b);  //insertion means finding common elements between 2 sets
        System.out.println(a);
    }
}
// line no 10. we are searching for the value 25.
//floor(25) = Returns the greatest element that is less than or equal to 25.(return 20)
//ceiling(25) = Returns the smallest element that is greater than or equal to 25.(return 40)

//line 11. headSet(40) Returns all elements smaller than 40.
//tailSet(40) Returns all elements greater than or equal to 40.
//t.descendingSet(); Returns the elements in descending order.

