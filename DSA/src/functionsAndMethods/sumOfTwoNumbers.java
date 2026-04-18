package functionsAndMethods;

import javax.swing.plaf.synth.SynthTextAreaUI;
import java.util.Scanner;

public class sumOfTwoNumbers {

    public static int sumOfTwoNumbers(int a , int b){
        return a + b ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a , b ;

        System.out.print("Enter value of a: ");
        a = sc.nextInt();
        System.out.print("Enter value of b: ");
        b = sc.nextInt();


        System.out.print("Sum: " + sumOfTwoNumbers(a,b));

    }
}
