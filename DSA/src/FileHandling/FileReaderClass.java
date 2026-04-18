package FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class FileReaderClass {
    public static void main(String[] args) {
        String fileName = "FileHandling.txt";

        try(FileWriter fileWriter = new FileWriter(fileName)){
            System.out.println("File Created Successfully.");
            fileWriter.write("This is Hasnain raza chandio\nHello this is new line");
            System.out.print("Successfully completed");
        }catch(IOException exception){
            System.out.printf("Error: %s" , exception.getMessage());
        }

    }
}
