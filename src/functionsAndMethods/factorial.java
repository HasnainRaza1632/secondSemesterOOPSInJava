package functionsAndMethods;

import java.util.Scanner;

public class factorial {
    public static int printFactorail(int n){
        int factorail = 1;
        for (int i = 1 ; i <= n ; i++)
        {
            factorail *= i;
        }
        return factorail;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any number: ");
        int n = sc.nextInt();

        System.out.print("Factorial: " + printFactorail(n));
    }
}
