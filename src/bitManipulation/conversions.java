package bitManipulation;

import java.util.Scanner;

public class conversions {
    public static String decimalToBinary(int n){
        StringBuilder binary = new StringBuilder();

        while(n > 0){
            binary.append(n % 2);
            n /= 2;
        }

        return binary.reverse().toString();
    }
    public static double binaryToDecimal(int n){
        int i = 0 ;
        double power = 0;
        double answer = 0 ;
        int digit= 0 ;

        while (n > 0){
            digit = n % 10;
            power = digit * (Math.pow(2,i));
            answer +=power;
            n /= 10;
            i++;
        }

        return answer;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do{
            System.out.print("1)Binary to Decimal\n2)Decimal to Binary\n3)Exit\nEnter your choice: ");
            choice = sc.nextInt();

            if(choice == 1 || choice == 2) {
                System.out.print("Enter number: ");
                int n = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println(n + " in Decimal: " + binaryToDecimal(n));
                        break;
                    case 2:
                        System.out.println(n + " in binary: " + decimalToBinary(n));
                        break;
                }
            }
            else if(choice != 3){
                System.out.println("Invalid choice. Try again.");
            }

        }while(choice != 3);
        System.out.println("Program exited successfully.");
    }
}
