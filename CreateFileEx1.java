import java.io.File;
import java.io.IOException;

public class CreateFileEx1 {
    public static void main(String[] args) {
        try {
            File file = new File("Sample.txt");
            if (file.createNewFile()) {
                System.out.println("File Created SSucessfully : " + file.getName());

            } else {
                System.out.println("File Already Exist");

            }
        } catch (IOException e) {
            System.out.println("Error Occured while Creating file");
            e.printStackTrace();
        }

    }
}
