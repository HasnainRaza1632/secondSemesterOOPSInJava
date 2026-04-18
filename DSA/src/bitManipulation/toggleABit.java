package bitManipulation;

import java.util.Scanner;

public class toggleABit {
    public static void main(String[] args) {
        int n = 10 ;
        int postion = 1;
        int bitWise = 1<<postion;

        int result = n ^ (bitWise);

        System.out.print(result);
    }
}
