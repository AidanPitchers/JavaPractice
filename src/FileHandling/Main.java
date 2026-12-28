package FileHandling;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main() {


        /*
        4 popular options

        FileWriter = Good for small or medium-sized text files
        BufferWriter = Better performance for large amounts of text
        PrintWriter = Best for structured data, like reports or logs
        FileOutputStream = Best for binary files e.g. images, audio files

        This is only for FileWrite
         */
        String filepath = "C:\\Users\\Aidan\\IdeaProjects\\JavaRoadmap\\src\\FileHandling\\test.txt";
        String textContent = """
        I like pizza
        Its really good
        """;
        try(FileWriter writer = new FileWriter(filepath)){
            writer.write(textContent);
            System.out.println("The file has been updated");
        }catch (FileNotFoundException e){
            System.out.println("Could not find the file");
        }
        catch (IOException e){
            System.out.println("Could not write file");
        }


    }
}
