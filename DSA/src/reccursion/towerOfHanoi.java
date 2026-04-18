package reccursion;

import java.util.Scanner;

public class towerOfHanoi {
    public static void towerOfHanoiFunction(int n , String source , String helper , String destination){
        if(n == 1){
            System.out.println("Transfer " + n + " from " + source + " To " + destination);
            return;
        }
        towerOfHanoiFunction(n-1,source,destination,helper);
        System.out.println("Transfer " + n + " from " + source + " To " + destination);
        towerOfHanoiFunction(n-1,helper,source,destination);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        towerOfHanoiFunction(n,"S","H","D");
    }
}
