package functionsAndMethods;

import java.util.Scanner;

public class average {
    public static float printAverage(int a , int b , int c){
        return (a+b+c)/(float)3.0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter value of b: ");
        int b = sc.nextInt();
        System.out.print("Enter value of c: ");
        int c = sc.nextInt();

        System.out.print("Average: "+printAverage(a,b,c));
    }
}
