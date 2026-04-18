package NumberPatternLabTask;

import java.util.Scanner;

public class Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the marks: ");
        int marks = sc.nextInt();

        if(marks >= 50){
            System.out.print("Pass");
        }else{
            System.out.print("Fail");
        }
    }
}
