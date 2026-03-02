package functionsAndMethods;

import java.util.Scanner;

public class sumOfOddNumbers {
    public static int printSumOfOddNumbers(int n ){
        int sum = 0 ;

        for(int i = 1 ; i <= n ; i++){
            if(i%2 != 0){
                sum += i;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Value of n: ");
        int n = sc.nextInt();

        System.out.print("Sum of Odd numbers to N: " + printSumOfOddNumbers(n));
    }
}
