package bitManipulation;

public class getBit {
    public static void main(String[] args){
        int n = 16 ;
        int position = 4;
        int bitMask = 1<<position;

        if((bitMask & n) == 0){
            System.out.println("Bit was zero");
        }else{
            System.out.println("Bit was non-zero");
        }
    }
}
