package NumberPatternLabTask;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the temperature: ");
        int Ftemp = sc.nextInt();
        sc.nextLine();
        System.out.print("weather is raining or sunny: ");
        String weatherType = sc.nextLine();
        double temp =(Ftemp - 32) * 5.0 / 9.0;

        if(temp < 0){
            if(weatherType.equals("raining")){
                System.out.print("Wear a heavy coat and take an umbrella.");
            }if(weatherType.equals("sunny")){
                System.out.print("Wear a heavy coat and sunglasses.");
            }
        } if (temp >= 0 && temp <= 10) {
            if(weatherType.equals("raining")){
                System.out.print("Wear a warm jacket and take an umbrella.");
            }if(weatherType.equals("sunny")){
                System.out.print("Wear a warm jacket and sunglasses.");
            }
        } if (temp >= 11 && temp <= 20) {
            if(weatherType.equals("raining")){
                System.out.print("Wear a light jacket and take an umbrella.");
            }if(weatherType.equals("sunny")){
                System.out.print("Wear a light jacket and sunglasses.");
            }
        }if (temp > 20) {
            if(weatherType.equals("raining")){
                System.out.print("Wear light clothing and take an umbrella.");
            }if(weatherType.equals("sunny")){
                System.out.print("Wear light clothing and sunglasses.");
            }
        }
    }
}
