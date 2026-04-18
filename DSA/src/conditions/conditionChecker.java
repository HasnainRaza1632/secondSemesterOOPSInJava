package conditions;

import java.util.Scanner;

public class conditionChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter value of b: ");
        int b = sc.nextInt();

        if(a > b){
            System.out.print("A is Greater than B.");
        } else if (b > a) {
            System.out.print("B is Greater than A.");
        }else{
            System.out.print("A and B are Equal.");
        }
    }
}
