package array;

public class LinearSearch {
    public static void main(String[] args) {
        int arr[]={10,20,30,40,50};
        int search =30;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==search){
                System.out.println("Element found at index:" +i);
            }
        }
      //  System.out.println("Element not found");
    }
}
//Time and space complexity:
// Best case: O(1) – element found at first position.
// Average case: O(n).
// Worst case: O(n) – element found at last position or not found.
// Space complexity: O(1) – no extra data structure is required.