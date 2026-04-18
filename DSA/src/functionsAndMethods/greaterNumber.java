package functionsAndMethods;

import java.util.Scanner;

public class greaterNumber {
    public static int printGreaterNumber(int a , int b){
        if(a > b)
            return a;
        else
            return b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Greater: " + printGreaterNumber(a,b));
    }
}
