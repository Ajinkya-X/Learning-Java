public class loops {
    public static void main(String[] args) {

        // For Loop Syntax : for(intialization; condition; increment)

        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        // While Loop

        int sec = 10;

        while (sec > 0) {
            System.out.println(sec);
            sec--;
        }

        // Do While Loop

        int s = 10;
        do {
            System.out.println(s);
            s--;
        } while (s > 0);

        // For loop with if and continue statement

        for (int a = 0; a <= 10; a++) {
            if (a == 3) {
                continue;
            }
            System.out.println("Hello World " + a);
        }

    }
}
