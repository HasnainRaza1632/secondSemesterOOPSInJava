package conditions;
import java.util.Scanner;

public class useOfSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Press any button from 1 to 3: ");
        int choice = sc.nextInt();

        switch (choice){
            case 1:
                System.out.print("Hello.");
                break;
            case 2:
                System.out.print("Namsta.");
                break;
            case 3:
                System.out.print("Bonjour.");
                break;
            default:
                System.out.print("Invalid inputs.");
        }
    }
}
