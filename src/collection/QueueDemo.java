package collection;
import java.util.*;

public class QueueDemo {
    public static void main(String[] args) {
        Queue<String> q = new ArrayDeque<>();
        q.offer("first"); q.offer("second");
        System.out.println(q.poll() + " " +q.peek()); // peek() return top element but do not remove
        Deque<Integer> stack = new ArrayDeque<>(); //LIFO
        stack.push(1); stack.push(2); // push () used to insert element
        System.out.println(stack.pop() + " "+ stack); // pop() remove top element & also return it
        PriorityQueue<Integer> min = new PriorityQueue<>(List.of(5,1,3));
        PriorityQueue<Integer> max = new PriorityQueue<>(Comparator.reverseOrder());
        max.addAll(min);
        System.out.println(min.poll()+ " "+ max.poll());
    }
}
// Comparator = custom logic object sorted