package NumberPatternLabTask;

import java.util.Scanner;

public class fib {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        if(number < 1){
            System.out.println("Invalid Number.");
        }else{
            for(int i = 2 ; i < Math.sqrt(number) ; i++){
                if(number%i == 0){
                    System.out.print("Not Prime Number ");
                    return;
                }
            }
            System.out.print("Prime number.");
        }
    }
}
