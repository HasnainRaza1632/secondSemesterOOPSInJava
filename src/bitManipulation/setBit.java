package bitManipulation;

public class setBit {
    public static void main(String[] args){
        int n = 5; // 0 1 0 1
        int position = 1;
        int bitMask = 1<<position;

        int newNumber = bitMask | n ;
        System.out.println(newNumber);
        }
    }

