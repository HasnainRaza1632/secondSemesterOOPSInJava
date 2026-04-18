package ExceptionHandling;

import java.util.Scanner;

public class ChallengeQuestion {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any interger: ");
        int first = sc.nextInt();
        System.out.print("Enter the second interger: ");
        int second = sc.nextInt();

        try{
            int arr[] = new int[1];
            System.out.println(arr[5]);
            System.out.print(first/second);
        }catch (ArithmeticException exception){
            if(exception.getMessage().equalsIgnoreCase("/ by zero")){
                System.out.printf("Division by Zero occurs.");
            }else{
                throw exception;
            }
        }
    }
}
