
public class ExceptionHandlingEx2 {
    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;

            // int result = a / b;
            // System.out.println(result);

            int arr[] = { 1, 2, 3 };
            System.out.println(arr[4]);

        } catch (ArithmeticException e) {
            System.out.println("Can't Divided by 0");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array error");
        }
        System.out.println("Program is running...");
    }

}
