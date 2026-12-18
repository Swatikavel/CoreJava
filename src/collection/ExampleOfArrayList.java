package collection;
import java.util.*;

public class ExampleOfArrayList {
    public static void main(String[] args) {
List<String> list = new ArrayList<>();
list.add("A"); list.add("B"); list.add("C");
list.add(1,"X");
list.set(0,"Z");//Z,X,B,C
        System.out.println(list + " "+list.get(2)+" "+list.indexOf("C"));
        list.remove("X");
        System.out.println(list);
        List<Integer>nums = new ArrayList<>(List.of(10,20,30));
        nums.remove(1); //20  remove by index
        nums.remove(Integer.valueOf(10)); //only 30 pending remove by value
        System.out.println(nums);
        System.out.println(list.subList(0,2));
        System.out.println(list.subList(0,3));
        nums.add(0,5);



    }
}
