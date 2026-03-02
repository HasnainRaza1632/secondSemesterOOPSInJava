package conditions;

import java.util.Scanner;

public class ageProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if(age >= 18 ){
            System.out.println("Your are Eligible to vote.");
        }
        else{
            System.out.print("Your are not-eligible to vote.");
        }
    }
}
