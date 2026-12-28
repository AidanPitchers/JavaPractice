package FileHandling;


import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.SQLOutput;

public class Read {
    public static void main() {
        /*
        Reading from a file has 3 popular options

        BufferedReader + FileReader: Best for reading text files line by line
        FileInputStream: best for binary files
        RandomAccessFile: best for read/ write specific portions of a large file

        For this we will use BufferedReader + FileReader
         */

        String filepath = "C:\\Users\\Aidan\\IdeaProjects\\JavaRoadmap\\src\\FileHandling\\test.txt";
        String textContent = """
        I like pizza
        Its really good
        """;

        try(BufferedReader reader = new BufferedReader(new FileReader(filepath))) {
            String line;
            while((line = reader.readLine()) != null){
                System.out.println(line);
            }
        }catch (FileNotFoundException e){
            System.out.println(e + ": File not found");
        }catch (IOException e){
            System.out.println(e + ": Input/Output error");
        }
    }
}
