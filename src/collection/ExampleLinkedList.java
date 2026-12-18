package collection;

import java.util.Iterator;
import java.util.LinkedList;

public class ExampleLinkedList {
    public static void main(String[] args) {
        LinkedList<String>fruits= new LinkedList<>();
        //1.Add elements at end.
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        System.out.println("After add(): "+fruits);

        //2.Add specific index
        fruits.add(1,"Orange");
        System.out.println("After add(index, element):" + fruits);

        //3.Offer, Poll, Peek (Queue-like methods)
        fruits.offer("Grapes");  // add at end
        fruits.offerFirst("Kiwi"); // add at start
        fruits.offerLast("Papaya");
        System.out.println("After offer methods: " + fruits);

        System.out.println("Peak(): " + fruits.peek()); // view head
        System.out.println("Poll():" +fruits.poll()); //remove head
        System.out.println(" After poll():" +fruits);

        // 8. Iteration
        System.out.print("For-each iteration: ");
        for (String f : fruits) {
            System.out.print(f + " ");
        }
        System.out.println();

        System.out.print("Iterator: ");
        Iterator<String> it = fruits.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        System.out.print("Descending Iterator: ");
        Iterator<String> dit = fruits.descendingIterator();
        while (dit.hasNext()) {
            System.out.print(dit.next() + " ");
        }
        System.out.println();

    }
}
