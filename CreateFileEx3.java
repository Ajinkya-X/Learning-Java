import java.io.File;
import java.io.IOException;

public class CreateFileEx3 {
    public static void main(String[] args) {
        try {
            File file = new File("Sample1.txt");
            if (file.createNewFile()) {
                System.out.println("File Created Sucessfully : " + file.getAbsolutePath());

            } else {
                System.out.println("File Already Exist" + file.getAbsolutePath());

            }
        } catch (IOException e) {
            System.out.println("Error Occured while Creating file");
            e.printStackTrace();
        }

    }
}
