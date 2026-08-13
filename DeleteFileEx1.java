import java.io.File;

public class DeleteFileEx1 {
    public static void main(String[] args) {
        File file = new File("Sample.txt");
        if (file.exists()) {
            if (file.delete()) {
                System.out.println("File Deleted Sucessfully ");
            } else {
                System.out.println("Unable to Delete ");
            }
        } else {
            System.out.println("File not found ");

        }

    }
}
