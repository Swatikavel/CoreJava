package loops_practice;

public class SubsetSorting {
    static void main() {
int [] arr ={1,2,3};
for (int i=0; i< arr.length;i++){
    String subset = "  ";
    for (int j=i; j< arr.length;j++){
        subset += arr[j];
        System.out.println(subset);
    }
}
    }
}