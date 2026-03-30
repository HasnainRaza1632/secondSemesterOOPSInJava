package reccursion;

public class print5TO1 {
    public static void printFun(int x){
        if(x == 0)
            return;
        printFun(x-1);
        System.out.println(x);

    }
    public static void main(String[] args) {
        printFun(5);
    }
}
