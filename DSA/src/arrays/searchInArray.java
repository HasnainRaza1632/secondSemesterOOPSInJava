package arrays;

import java.util.Scanner;

public class searchInArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];

        for(int i = 0 ; i < marks.length ; i++){
            marks[i] = sc.nextInt();
        }

        System.out.print("Enter Number that u want to find in Array: ");
        int number = sc.nextInt();

        for (int i = 0 ; i < marks.length ; i++){
            if(marks[i] == number){
                System.out.print("Number found at index: " + i);
                break;
            }
        }
    }
}
