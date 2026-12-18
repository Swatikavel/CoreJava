package array;
import java.util.*;


public class StreamDemo {
    public static void main(String[] args) {
        // With Stream
//        List<Integer> numbers =
//                Arrays.asList(10, 15, 20, 25, 30);
//
//        numbers.stream()
//                .filter(n -> n % 2 == 0)
//                .forEach(System.out::println);

         //Without Stream
        List<Integer> numbers =
                Arrays.asList(10, 15, 20, 25, 30);

        for (Integer n : numbers) {
            if (n % 2 == 0) {
                System.out.println(n);
            }
        }
    }
}

