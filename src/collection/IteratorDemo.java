package collection;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class IteratorDemo {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>(List.of(1, 2, 3, 4));
        try { for (Integer n : a) if (n == 1) a.remove(n); }
        catch (ConcurrentModificationException e) {
            System.out.println("CME");
        }
        Iterator<Integer> it = a.iterator();
        while (it.hasNext()) if (it.next() % 2 == 0) it.remove();   // safe
        System.out.println(a);
        List<Integer> c = new CopyOnWriteArrayList<>(List.of(1, 2));
        for (Integer n : c) c.add(n + 10);        // iterates over a snapshot
        System.out.println(c);
        ListIterator<Integer> li = a.listIterator();
        while (li.hasNext()) li.set(li.next() * 100); //3*100
        System.out.println(a);




    }
}
