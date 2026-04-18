package reccursion;

import java.util.Scanner;

public class firstAndLastOccuranceOfAnElement {
    static int first = -1 , last = -1 ;
    public static void findLastOccurance(String str ,char currentElement, int i){

        if(i == str.length()){
            System.out.print("First: " + first + "\nLast: " + last);
            return;
        }

        if(str.charAt(i) == currentElement){
            if(first == -1){
                first = i ;
            }else {
                last = i ;
            }
        }
        findLastOccurance(str,currentElement,i+1);

    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String str = "aaabbbcccddaddd";
        System.out.print("Enter any charater: ");
        char ch = sc.next().charAt(0);

        findLastOccurance(str, ch,0);
    }
}
