package collection;
import java.util.*;

public class CollectionMethods {
    public static void main(String[] args) {
            ArrayList al = new ArrayList();
//        al.add(100);  // Add() elements
//        al.add(200);
//        al.add("Deepak");
//        al.add('c');
//        System.out.println(al);

        al.add(100);
        al.add(200);
        al.add(300);
        ArrayList al2= new ArrayList();
        al2.add("aaa");
        al2.add("bbb");
        al2.add("ccc");
        System.out.println(al.isEmpty());  // check whether object is empty return boolean value
        System.out.println(al.contains(500));// check the contain and return boolean value
        System.out.println(al2);
        al.addAll(al2);   // AddAll () add elements 1 Collection in to another collection
        System.out.println(al);
        System.out.println(al.size());  // To check size of collection object
       // System.out.println(al.remove(100));  // used index for Integer this case Runtime exception
        System.out.println(al.remove(0)); // remove index 0 / 100.
        System.out.println(al);
        System.out.println(al.remove("ccc")); // String directly remove no need index
        System.out.println(al);
        System.out.println(al.removeAll(al2)); // a1 elements remove which are present in al2.
        System.out.println(al);
        System.out.println(al2);
        al.clear();



        }
    }
