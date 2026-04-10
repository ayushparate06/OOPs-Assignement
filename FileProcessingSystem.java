import java.io.FileReader;
import java.io.IOException;

public class FileProcessingSystem {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("test.txt");
            fr.read();
            fr.close();
        } catch (IOException e) {
            System.out.println("IO Exception");
        } finally {
            System.out.println("Finally block");
        }
    }
}