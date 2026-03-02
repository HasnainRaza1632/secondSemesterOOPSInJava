package conditions;

import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a , b ;
        System.out.println("1)Addition\n2)Subtraction\n3)Multiplication\n4)Division\n5)modulas.");
        int choice = sc.nextInt();

        switch (choice){
            case 1:
                System.out.print("Enter value of a: ");
                a = sc.nextInt();

                System.out.print("Enter value of b: ");
                b = sc.nextInt();

                System.out.print("Addition:" + (a+b) );
                break;
            case 2:
                System.out.print("Enter value of a: ");
                a = sc.nextInt();

                System.out.print("Enter value of b: ");
                b = sc.nextInt();

                System.out.print("Addition:" + (a-b) );
                break;
            case 4:
                System.out.print("Enter value of a: ");
                a = sc.nextInt();

                System.out.print("Enter value of b: ");
                b = sc.nextInt();

                System.out.print("Addition:" + (a*b) );
                break;
            case 5:
                System.out.print("Enter value of a: ");
                a = sc.nextInt();

                System.out.print("Enter value of b: ");
                b = sc.nextInt();

                System.out.print("Addition:" + (float)(a/b) );
                break;
            case 6:
                System.out.print("Enter value of a: ");
                a = sc.nextInt();

                System.out.print("Enter value of b: ");
                b = sc.nextInt();

                System.out.print("Addition:" + (a%b) );
                break;
            default:
                System.out.println("Invalid input.");
        }

    }
}
