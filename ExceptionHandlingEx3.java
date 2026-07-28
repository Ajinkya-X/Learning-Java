
public class ExceptionHandlingEx3 {
    public static void main(String[] args) {

        try {
            // int a = 10;
            // int b = 0;

            // int result = a / b;
            // System.out.println(result);

            int arr[] = { 1, 2, 3 };
            System.out.println(arr[4]);

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            System.out.println("Program is Finally block...");
        }
        System.out.println("Program is running...");
    }

}
