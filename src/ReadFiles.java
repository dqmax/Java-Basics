import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFiles {
    public static void main(String[] args) {
        // How to read files in Java

        // BufferedReader + FileReader: use for text line-by-line files
        // FileInputStream: use for binary files
        // RandomAccessFile: use for specific portions of a large file

        String filePath = "C:\\Users\\maxpr\\OneDrive\\Рабочий стол\\words.txt";

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
        } catch(FileNotFoundException e) {
            System.out.println("Could not locate file");
        } catch(IOException e) {
            System.out.println("Error reading file");
        }


    }
}