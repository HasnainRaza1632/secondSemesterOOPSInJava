package functionsAndMethods;

import java.util.Scanner;

public class multiplicationOfTwoNumber {
    public static int multiplicationOfNumbers(int a , int b) {
        return a * b ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        int a = sc.nextInt();

        System.out.print("Enter value of b: ");
        int b = sc.nextInt();

        System.out.print("Product: " + multiplicationOfNumbers(a,b));
    }
}
