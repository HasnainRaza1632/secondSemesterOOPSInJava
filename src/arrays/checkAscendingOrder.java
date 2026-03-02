package arrays;

import java.util.Scanner;

public class checkAscendingOrder {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] arr = {3,4,6,2};
        boolean isAscending = true;

        for (int i = 0 ; i < arr.length - 1 ; i++){
            if(arr[i] > arr[i+1]){
                isAscending = false;
                break;
            }
        }

        if(isAscending){
            System.out.println("Array is in ascending order.");
        }else{
            System.out.println("Array is not in ascending order.");
        }
    }
}
