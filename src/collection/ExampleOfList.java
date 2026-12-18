package collection;

import java.util.*;

public class ExampleOfList {
    public static void main(String[] args) {
        ArrayList <Integer> list = new ArrayList<>(11);
        list.add(1);
        list.add(1);
        list.add(1);
        list.add(1);
        list.add(1);
        list.add(4);
        list.add(3);
        list.add(2);
        list.add(6);
        list.add(1);
        list.add(1);
          Collections.sort(list);
         // Collections.sort(null); // Comparator custom sorting
        //Collections.sort(new MyComparator());
        System.out.println(list);


//        System.out.println(list.add(0)); // Get print index element.
//        System.out.println(list.size()); // print the total size ( number of elements).
//        for(int i=0; i<list.size();i++){
//            System.out.println(list.get(i)); // print the all elements exist in arraylist.
//        }
//        System.out.println(list.contains(30)); // Boolean result provide.
//        list.add(2,50);
//        list.set(2,80);
//        System.out.println(list);



    }
}
