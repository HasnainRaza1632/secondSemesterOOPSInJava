package ExceptionHandling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class exceptionsHandling {
    public static void main() throws InvalidArgumentStringContainException{
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the name: ");
        String name = sc.nextLine();

        if(name.contains("-")){
            throw new InvalidArgumentStringContainException("Contain -");
        }else{
            System.out.print(name);
        }
    }
}
