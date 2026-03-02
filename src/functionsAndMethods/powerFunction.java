package functionsAndMethods;

import java.util.Scanner;

public class powerFunction {
    public static int powerFunction(int ind , int p){

        int answer = 1;
        for (int i = 1 ; i <= p ; i++){
            answer *= ind;
        }
        return answer;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter index: ");
        int index = sc.nextInt();

        System.out.print("Enter power: ");
        int power = sc.nextInt();

        System.out.print("Answer: " + powerFunction(index,power));
    }
}
