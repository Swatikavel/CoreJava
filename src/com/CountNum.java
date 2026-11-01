package com;

public class CountNum {
    static void main() {
        int []arr={10,20,10,30,30,30};
        for (int i=0;i< arr.length;i++){
         Boolean counted = false;
            for (int k = 0; k < i; k++) {
                if (arr[i] == arr[k]) {
                    counted = true;
                    break;
                }
            }
            if (counted) {
                continue;
            }

            int count = 1;

            // Count occurrences of the current number
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            // Print only duplicate numbers
            if (count > 1) {
                System.out.println(
                        arr[i] + " occurs " + count + " times"
                );
            }
        }
    }
}
