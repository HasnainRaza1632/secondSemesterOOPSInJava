package problemSolving;

import java.util.Scanner;

public class automorphic {
    public static int squareOfNumber(int x){
        int answer = x ;
        for (int i = 1 ; i < 2 ; i++){
            answer *= answer;
        }
        return answer;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any number: ");
        int number = sc.nextInt();

        int LastTwoDigits = 0 ;
        int square = squareOfNumber(number);
        LastTwoDigits = square%100;


        if(LastTwoDigits == number){
            System.out.print("Number is automorphic.");
        }else {
            System.out.print("Number is not-automorphic.");
        }

    }
}
