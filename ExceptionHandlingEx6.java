public class ExceptionHandlingEx6 {
    public static void main(String[] args) {

        try {
            // Riky Code
            int a = 10;
            int b = 0;

            int result = a / b;
            System.out.println(result);

        } catch (ArithmeticException e) {
            // Handling Code
            System.out.println("Exception Handled");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception Handled");

        } catch (Exception e) {
            System.out.println("Exception Handled");

        } finally {
            // Always Execute
            System.out.println("Finally Bllock");
        }
    }
}
