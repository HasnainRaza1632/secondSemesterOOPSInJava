package advacePatterns;

public class solidRohmbus {
    public static void main(String[] args) {
        int n = 5;
        for(int i = 0 ; i < 5 ; i++){
            //spaces
            for(int j = 0 ; j < (n-i) ; j++){
                System.out.print(" ");
            }
            //stars
            for(int k = 0 ; k < n ; k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
