import java.io.File;
import java.io.IOException;

public class FileOperations {
    public static void main(String[] args) {
        try {
            File file = new File("C:\\Users\\ajink\\OneDrive\\Documents\\FileOperation.txt");
            File parentFolder = file.getParentFile();
            if (parentFolder != null && !parentFolder.exists()) {
                parentFolder.mkdirs();
            }
            if (file.createNewFile()) {
                System.out.println("File Created Sucessfully ");
            } else {
                System.out.println("File Already Exist");
            }
            System.out.println("File Name " + file.getName());
            System.out.println("File Path " + file.getAbsolutePath());
            System.out.println("Exist  " + file.exists());
            System.out.println("Readable " + file.canRead());
            System.out.println("Write " + file.canWrite());

        } catch (IOException e) {
            System.out.println("Error While Creating File " + e.getMessage());

        }

    }
}
