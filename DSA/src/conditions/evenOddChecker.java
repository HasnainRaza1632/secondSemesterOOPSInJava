package conditions;

import java.util.Scanner;

public class evenOddChecker {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        int n = sc.nextInt();
        if(n%2 == 0 ){
            System.out.print(n + " Is Even Number.");
        } else {
            System.out.print(n + " Is Odd Number.");
        }
    }
}
