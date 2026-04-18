package reccursion;

import java.util.Scanner;

public class xToThePowerNInLessTimeComplexity {
    public static int power(int x, int n){
        if(n == 1)
            return x;

        if(n%2 == 0){
            return power(x,n/2) * power(x,n/2);
        }else{
            return power(x,n/2) * power(x,n/2) * x;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of x: ");
        int x = sc.nextInt();
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        System.out.print(power(x,n));
    }
}
