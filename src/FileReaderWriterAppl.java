import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReaderWriterAppl {

    public static void main(String[] args) {
        // FileInputStream FileOutputStream
        // FileReader FileWriter

        try (FileReader in = new FileReader("test.txt"); FileWriter out = new FileWriter("toThisFile.txt")) {
            int c;
            while ((c = in.read()) != -1) {
                out.write(c);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

