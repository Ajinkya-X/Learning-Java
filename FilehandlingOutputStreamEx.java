import java.io.FileOutputStream;

public class FilehandlingOutputStreamEx {
    public static void main(String[] args) {

        try {
            FileOutputStream fos = new FileOutputStream("demo.txt", true);
            String message = "Hello Ajinkya , This is File OutputStream";
            byte[] data = message.getBytes();
            fos.write(data);
            fos.close();

            System.out.println("Data is Written Successfully");
        } catch (Exception e) {
            System.out.println("Exception Handled " + e.getMessage());
        }

    }
}
