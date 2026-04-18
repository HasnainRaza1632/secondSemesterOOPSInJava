package FileHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ChallengeQuestion {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the file name: ");
        String fileName = sc.nextLine();
        fileName = fileName + ".txt";
        //read
        try(FileReader fileReader = new FileReader(fileName)){
            int reader = 0;
            while((reader = fileReader.read()) != -1){
                System.out.print((char)reader);
            }
        } catch (FileNotFoundException exception){
            System.out.printf("%s not found" , fileName);
        }
        catch (IOException exception){
            System.out.printf("Exception occur: %s" , exception.getMessage());
        }
    }
}
