package Strings;

public class combineLengthOfStringInArrays {
    public static void main(String args[]){
        String[] names = {"Hasnain" , "Abdullah" , "Nawaz"};

        int totalLength = 0 ;

        for(int i = 0 ; i < names.length ; i++){
            totalLength += names[i].length();
        }

        System.out.println("Total Length: " + totalLength);
    }
}
