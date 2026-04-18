package bitManipulation;

public class clearBit {
    public static void main(String[] args) {
        int n = 5;
        int position = 2;
        int bitMask = 1<<position;

        int newNumber = ~(bitMask) & n;

        System.out.println(newNumber);
    }
}
