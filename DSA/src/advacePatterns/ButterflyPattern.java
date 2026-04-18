package advacePatterns;

public class ButterflyPattern {
    public static void main(String[] args){
        int n = 4 ;

        //TOP

        for(int i = 1 ; i <= n ; i++){
            //stars
            for(int j = 1 ; j <= i ; j++){
                System.out.print("*");
            }
            //spaces
            for (int k = 1 ; k <= 2*(n-i) ; k++){
                System.out.print(" ");
            }

            //stars
            for (int l = 1 ; l <= i ; l++){
                System.out.print("*");
            }
            System.out.println();
        }

        //BOTTOM

        for(int i = 0 ; i < n ; i++){
            //stars
            for(int j = 0 ; j < n-i ; j++){
                System.out.print("*");
            }

            //spaces

            for(int k = 0 ; k < 2*(i) ; k++ ){
                System.out.print(" ");
            }

            //stars
            for(int l = 0 ; l < n - i ; l++){
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
