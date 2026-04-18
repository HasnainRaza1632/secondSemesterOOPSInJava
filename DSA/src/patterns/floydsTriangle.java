package patterns;

public class floydsTriangle{
    public static void main(String[] args){
        int count = 1 ;
        int n = 5 ;
        for(int i = 1 ; i <= n ; i++){
            for(int j = 1 ; j <= i ; j++){
                System.out.print(count++ + " ");
            }
            System.out.println();
        }
    }
}