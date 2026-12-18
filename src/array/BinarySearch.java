package array;

import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int [] arr= {10,15,20,22,35};
        Arrays.sort(arr);
        int key =22;
        int index = Arrays.binarySearch(arr, key);
        System.out.println(key + "found at index: " + index);

    }
}
