package reccursion;

public class checkArrayIsSorted {
    public static boolean checkSorted(int arr[] , int i) {
        if(i == arr.length-1) {
            return true;
        }

        if(arr[i] < arr[i+1]) {
            return checkSorted(arr,i+1);
        }else {
            return false;
        }
    }
    public static void main(String[] args) {

        int arr[] = {7,1,2,3,4,5,6};
        int i = 0;

        if(checkSorted(arr,i)) {
            System.out.print("Array is sorted");
        }
        else {
            System.out.print("Array is not-sorted");
        }
    }
}
