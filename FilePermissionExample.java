import java.io.FilePermission;

public class FilePermissionExample {
    public static void main(String[] args) {
        // Define permission
        FilePermission permission = new FilePermission("sample.txt", "read");
        // Print permission details
        System.out.println("File: " + permission.getName());
        System.out.println("Actions: " + permission.getActions());
    }
}