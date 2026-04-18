package FileHandling;

import java.io.FileReader;
import java.io.IOException;

public class FileWriterClass {
    public static void main(String[]  args){
        String fileName = "FileHandling.txt";

        try(FileReader fileReader = new FileReader(fileName)){
            int reader = 0 ;
            do{
                reader = fileReader.read();
                System.out.print((char)reader);
            }while(reader != -1);
        }catch (IOException exception){
            System.out.printf("Exception occur: %s" , exception.getMessage());
        }
    }
}
