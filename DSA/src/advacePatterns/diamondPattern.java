package advacePatterns;

public class diamondPattern {
    public static void main(String[] args) {
        int n = 4 ;

        //TOP

        for (int i = 1 ; i <= n ; i++){
            //spaces
            for (int j = 1 ; j <= n - i ; j++){
                System.out.print(" ");
            }
            //stars
            for (int k = 1 ; k <= 2*(i) - 1 ; k++){
                System.out.print("*");
            }
            System.out.println();
        }

        //BOTTOM

        for (int i = 0 ; i < n ; i++){
            //spaces
            for (int j = 0 ; j < i ; j++ ){
                System.out.print(" ");
            }
            //stars
            for (int k = 0 ; k < 2*(n-i) - 1 ; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
