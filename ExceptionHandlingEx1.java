
public class ExceptionHandlingEx1 {
    public static void main(String[] args) {

        try {
            // Riky Code
            int a = 10;
            int b = 0;

            int result = a / b;
            System.out.println(result);

        } catch (ArithmeticException e) {
            // Handling Code
            System.out.println("Can't Divided by 0");

        } finally {
            // Always Execute
        }

    }
}
