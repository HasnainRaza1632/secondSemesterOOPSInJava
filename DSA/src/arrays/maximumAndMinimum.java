package arrays;

import java.util.Scanner;

public class maximumAndMinimum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {1,2,3,4,56,6,-1};
        int maximum = arr[0];

        for(int i = 0 ; i < arr.length; i++){
            if(maximum < arr[i]){
                maximum = arr[i];
            }
        }

        int minimum = arr[0];

        for (int i = 0 ; i < arr.length;i++){
            if(minimum > arr[i]){
                minimum = arr[i];
            }
        }

        System.out.print("Maximum: " + maximum + "\nMinimum: " + minimum);
    }
}
