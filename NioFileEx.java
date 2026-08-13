import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class NioFileEx {
    public static void main(String[] args) {
        try {
            Path path = Path.of("ModernFile.txt");
            Files.createFile(path);
            System.out.println("File Created Sucesfully");

        } catch (IOException e) {
            e.setStackTrace(null);
        }

    }
}
