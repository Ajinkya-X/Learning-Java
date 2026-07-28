import java.io.FileReader;
import java.io.IOException;

public class ExceptionHandlingEx4 {

    public static void readFile() throws IOException {

        FileReader fr = new FileReader("abc.txt");

    }

    public static void main(String[] args) throws IOException {
        readFile();

    }
}
