package reccursion;

public class Subsequences {
    public static void subsequencesPrint(String str , int index , String newString){
        //Base Case
        if(index == str.length()){
            System.out.println(newString);
            return;
        }
        //TO be 
        char currentChar = str.charAt(index);
        subsequencesPrint(str, index+1, newString+currentChar);
        //not to be 
        subsequencesPrint(str, index+1, newString);

    }
    public static void main(String[] args) {
        String str = "abc";
        subsequencesPrint(str, 0, "");

        

    }
}
