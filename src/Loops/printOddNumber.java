package Loops;

import java.util.Scanner;

public class printOddNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of a: ");
        int a = sc.nextInt();

        int i = 0 ;
        while(i <= a){

            if(i%2 != 0){
                System.out.print(i + " ");
            }
            i++;

        }
    }
}
