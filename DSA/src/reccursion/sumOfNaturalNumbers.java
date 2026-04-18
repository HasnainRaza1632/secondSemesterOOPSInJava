package reccursion;

public class sumOfNaturalNumbers {
    public static int sumOfNNaturalNumber(int x){
        if(x == 0)
            return 0;
        return x + sumOfNNaturalNumber(x-1);
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println(sumOfNNaturalNumber(n));
    }
}
