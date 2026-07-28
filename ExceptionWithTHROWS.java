public class ExceptionWithTHROWS {
    public static void main(String[] args) {

        try {
            int age = 18;

            if (age <= 18) {
                throw new ArithmeticException("Age is less than 18");
            }
            System.out.println("Eligible");
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            System.out.println("Proggram is finally Block");
        }
        System.out.println("Prrogram is running...");
    }
}
