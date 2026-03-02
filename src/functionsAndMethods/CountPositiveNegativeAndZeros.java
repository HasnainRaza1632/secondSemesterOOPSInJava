package functionsAndMethods;

import java.util.Scanner;

public class CountPositiveNegativeAndZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x;
        int positiveCounter = 0 , negativeCounter = 0 ;
        do {
            System.out.print("Enter Any number: ");
            x = sc.nextInt();

            if(x >= 0) positiveCounter++;
            else negativeCounter++;
        }while (x != 0);

        System.out.print("Postive numbers enter by user: " + positiveCounter + "\nNegative numbers enter by user: " + negativeCounter);
    }
}
