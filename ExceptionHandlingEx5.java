public class ExceptionHandlingEx5 {
    public static void main(String[] args) {
        // Try with finally

        try {
            // Riky Code
            int a = 10;
            int b = 0;

            int result = a / b;
            System.out.println(result);

        } finally {
            // Always Execute
            System.out.println("Finally Block");
        }
    }
}
