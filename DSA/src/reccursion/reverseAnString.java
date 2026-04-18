package reccursion;

import java.util.Scanner;

public class reverseAnString {
    public static void reverseString(String str,int i){
        if(i == 0){
            System.out.println(str.charAt(i));
            return;
        }
        System.out.print(str.charAt(i));
        reverseString(str,i-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter any String: ");
        String str = sc.nextLine();

        reverseString(str,str.length()-1);
    }
}
