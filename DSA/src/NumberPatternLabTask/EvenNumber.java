package NumberPatternLabTask;

public class EvenNumber {
    public static void main(String args[]){
        int evenSum = 0 ;

        for(int i = 1 ; i <=100 ; i++){
            if(i%2 == 0){
                evenSum +=i ;
            }
        }
        System.out.print("Sum of even numbers between (1 to 100): " + evenSum);
    }
}