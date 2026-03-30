package reccursion;

import java.util.Scanner;

public class factorialInRecussion {
    public static int facOfNumber(int n){
        if(n == 0)
            return 1;
        return n * facOfNumber(n-1);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any number: ");
        int n = sc.nextInt();

        System.out.print("Factorail: "+facOfNumber(n));
    }
}
