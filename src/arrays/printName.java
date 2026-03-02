package arrays;

import java.util.Scanner;

public class printName {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of Array: ");
        int size = sc.nextInt();
        sc.nextLine();

        String[] names = new String[size];

        for (int i = 0 ; i < size ; i++){
            System.out.println("Enter name at " + (i+1) + " index");
            names[i] = sc.nextLine();
        }

        for(int i = 0 ; i < size ; i++){
            System.out.println("Name: " + names[i] + " Index : " + (i+1));
        }
    }

}
