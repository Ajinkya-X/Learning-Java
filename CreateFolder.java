import java.io.File;

public class CreateFolder {
    public static void main(String[] args) {
        try {
            File folder = new File("Samplee");
            if (folder.mkdir()) {
                System.out.println("Folder Created Sucessfully : " + folder.getName());
                System.out.println("Folder Created Sucessfully : " + folder.getAbsolutePath());

            } else {
                System.out.println("Folder Already Exist at Location : " + folder.getAbsolutePath());

            }
        } catch (Exception e) {
            System.out.println("Error Occured while Creating Folder");
            e.printStackTrace();
        }

    }
}
