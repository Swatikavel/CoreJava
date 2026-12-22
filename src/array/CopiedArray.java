package array;

import java.util.Arrays;

public class CopiedArray {
    public static void main(String[] args) {
        int [] arr = {10,20,30};
        int[] tempArr = arr.clone();
        System.out.println(Arrays.toString(tempArr));
    }
}
