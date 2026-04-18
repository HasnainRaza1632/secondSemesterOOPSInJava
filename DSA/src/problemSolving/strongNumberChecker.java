package problemSolving;

import java.util.Scanner;

public class strongNumberChecker {
    public static int fact(int n){
        if(n == 0)
            return 1;

        return n * fact(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number: ");
        int number = sc.nextInt();
        int tempNumber = number ;

        int factorailSum = 0 ;

        while(tempNumber != 0){
           factorailSum += fact(tempNumber%10);
           tempNumber /= 10;
        }

        if(factorailSum == number){
            System.out.print(number + " is strong.");
        }else{
            System.out.print(number + " is not strong.");
        }
    }
}
