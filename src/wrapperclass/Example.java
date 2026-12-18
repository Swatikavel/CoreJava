package wrapperclass;

import java.util.ArrayList;

public class Example {
    public static void main(String[] args) {
        int a = 100;
        //ArrayList<int>list=new ArrayList<>();  Invalid
        ArrayList<Integer>list=new ArrayList<>();
        list.add(a);
        System.out.println(a);

    }
}
// In Java Collections such as ArrayList cannot use primitive types as their generic type argument.

