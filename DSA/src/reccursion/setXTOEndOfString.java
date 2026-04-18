package reccursion;

public class setXTOEndOfString {
    public static void countX(String str , int index , String newStr , int count){
        if(index == str.length()){
            for (int i = 0 ; i < count ; i ++){
                newStr += 'x';
            }
            System.out.print(newStr);
            return;
        }
        if(str.charAt(index) ==  'x'){
            count++;
        }
        else {
             newStr += str.charAt(index);
        }
         countX(str,index+1 , newStr, count);
    }
    public static void main(String[] args) {
        String str = "axbcxxd";
        String newString = "";
        countX(str , 0 , newString , 0 );

    }
}
