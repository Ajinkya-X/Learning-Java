import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class NioFileDeletion {
    public static void main(String[] args) {
        try {
            Files.delete(
                    Path.of("c:\\Users\\ajink\\OneDrive\\Pictures\\Screenshots\\Screenshot 2026-08-05 141444.png"));
            System.out.println("File deleted");
        } catch (IOException e) {
            System.out.println("Error deleting file: " + e.getMessage());
        }
    }
}