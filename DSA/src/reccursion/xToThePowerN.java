package reccursion;

import java.util.Scanner;

public class xToThePowerN {
    public static int power(int x , int n){
        if(n == 1)
            return x;
        return x * power(x,n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of x: ");
        int x = sc.nextInt();
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        System.out.print(power(x,n));
    }
}
