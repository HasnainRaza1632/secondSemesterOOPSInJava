package bitManipulation;

import java.util.Scanner;

public class updateBit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 5 ;
        int position = 2 ;
        System.out.print("Enter Operation: ");
        int operation = sc.nextInt();

        int bitMask = 1<<position;

        if(operation == 1 ){
            int newNumber = bitMask | n ;
            System.out.print(newNumber);
        }else {
            int newNumber = ~(bitMask) & n;
            System.out.print(newNumber);
        }

    }
}
