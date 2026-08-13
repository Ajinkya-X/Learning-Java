import java.io.File;
import java.io.IOException;

public class CreateFileEx2 {
    public static void main(String[] args) {
        try {
            File file = new File("C:\\Users\\ajink\\OneDrive\\Documents\\Sample.txt");
            if (file.createNewFile()) {
                System.out.println("File Created Sucessfully : " + file.getName());

            } else {
                System.out.println("File Already Exist");

            }
        } catch (IOException e) {
            System.out.println("Error Occured while Creating file");
            e.printStackTrace();
        }

    }
}
