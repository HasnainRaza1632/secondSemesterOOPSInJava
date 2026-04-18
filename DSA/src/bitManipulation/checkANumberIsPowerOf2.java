package bitManipulation;

import java.util.Scanner;

public class checkANumberIsPowerOf2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any number: ");
        int n = sc.nextInt();

        if((n & ( n - 1 )) == 0 ){
            System.out.print("Give Number is power of 2");
        }else {
            System.out.print("Give Number is not power of 2");
        }
    }
}
