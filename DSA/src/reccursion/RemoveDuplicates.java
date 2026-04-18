package reccursion;

public class RemoveDuplicates {
    public static boolean[] map = new boolean[26];

    public static void removeDublicates(String str , int index ,  String newString){

        if (index == str.length()) {
            System.out.println(newString);
            return;
        }
        if(map[str.charAt(index) - 'a'] == true){
            removeDublicates(str, index+1, newString);
        }else {
            newString += str.charAt(index);
            map[str.charAt(index) - 'a' ] = true;
            removeDublicates(str, index+1, newString);
        }

    }
    public static void main(String[] args) {
        String str = "abbccda";
        removeDublicates(str , 0 , "");
    }
}
