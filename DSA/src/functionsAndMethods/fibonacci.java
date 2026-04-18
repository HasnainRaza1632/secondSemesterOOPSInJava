package functionsAndMethods;

import java.util.Scanner;

public class fibonacci {
    public static int fib(int x){
        if(x == 0)
            return 0;
        else if (x == 1)
            return 1;
        return fib(x-1) + fib(x-2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any number: ");
        int n = sc.nextInt();

        for (int i = 0 ; i < n ; i++){
            System.out.print(fib(i) + " ");
        }
    }
}
