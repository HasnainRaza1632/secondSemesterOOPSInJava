package Strings;

import java.util.Scanner;

public class replaceStrings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String result = "";

        System.out.print("Enter any String: ");
        String str = sc.nextLine();

        for (int i = 0 ; i < str.length() ; i++){
            if(str.charAt(i) == 'e'){
                result += 'i';
            }else{
                result += str.charAt(i);
            }
        }

        System.out.print("Orginal:" + str + "\nResult: " + result);

    }
}
