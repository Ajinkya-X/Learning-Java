public class ThreadSleepDemo {
    public static void main(String[] args) {

        try {
            System.out.println("Program Start");
            Thread.sleep(3000); // Sleep for 3000 milliseconds (3 seconds)
            System.out.println("Program Resume after 3 sec");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}