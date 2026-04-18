package advacePatterns;

public class numberPyramid {
    public static void main(String[] args) {
        int n = 5 ;
        for(int i = 1 ; i <= n ; i++){
            //spaces
            for (int j = 0 ; j < (n-i) ; j++){
                System.out.print(" ");
            }
            for (int k = 0 ; k < i ; k++){
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
