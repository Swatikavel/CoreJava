package collection;
import java.util.*;

public class StackExample {
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push("Deepak");
        s.push("Swati");
        s.push(200);
        s.push(100.10);

        System.out.println(s);
        System.out.println(s.pop()); // remove top most elements
        System.out.println(s.peek());
        System.out.println(s);
        System.out.println(s.search("Swati"));
        System.out.println(s.search(100.77)); // not present print negative num
        System.out.println(s.empty());

    }
}
