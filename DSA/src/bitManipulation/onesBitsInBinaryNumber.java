package bitManipulation;

import java.util.Scanner;

public class onesBitsInBinaryNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int tempN = n;
        int count = 0 ;
        int digits = 0 ;

        while(tempN > 0){
            tempN /= 2;
            digits++;
        }

        for (int i = 0 ; i < digits ; i++){
            int bitMask = 1 <<i;
            if((bitMask & n) != 0){
                count++;
            }
        }

        System.out.println(count);
    }
}
