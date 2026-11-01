package basic_java.array;
import java.util.List;
import java.util.ArrayList;

public class ArrayListExample {
    public static void main (String[] args){
        List<String> fruits = new ArrayList<>();
        // 1. Insert at end
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Guava");
        System.out.println("After adding at end: " + fruits);
        // 2. Insert at specific index
        fruits.add(1, "Orange"); // insert at index 1
        System.out.println("After inserting at index 1: " + fruits);
        //3. Get Element by index
        String fruit = fruits.get(2);
        System.out.println("Element at index 2:" +fruit );
        //4. Update (set)element at index
        fruits.set(2,"Pineapple");
        System.out.println("Set New Element:" +fruits);
        //5. Remove by index
        fruits.remove(0);
        System.out.println("Remove Element:" +fruits);
    //6. Remove by value
        fruits.remove("Orange");
        System.out.println("Remove Value:" +fruits);
        //7. Check if list contains an element
        System.out.println("Contains Apple?" +fruits.contains("Apple"));
        // 8. Iterate using for-each loop
        System.out.print("Iterating: ");
        for (String f : fruits) {
            System.out.print(f + " ");
        }
        System.out.println();
        // 9. Get size of list
        System.out.println("Size of list: " + fruits.size());
        // 10. Clear the list
        fruits.clear();
        System.out.println("After clearing: " + fruits);

    }
}
