package functionsAndMethods;

import java.util.Scanner;

public class circumferenceOfCircle {
    public static double printCircumference(int r){
        double PI = 3.14;
        return 2*(PI)*r;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of circle: ");
        int r = sc.nextInt();

        System.out.print("Circumference: " + printCircumference(r));
    }
}
