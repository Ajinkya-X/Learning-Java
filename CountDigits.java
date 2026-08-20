public class CountDigits {
    public static void main(String[] args) {

        int n = 70288307;
        int count = 0;

        while (n > 0) {
            count++;
            n = n / 10;
        }

        System.out.println("Digits = " + count);
    }
}
