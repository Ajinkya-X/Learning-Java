public class swtichh {
    public static void main(String[] args) {

        int value = 2;

        switch (value) {
            case 1 -> System.out.println("Value is 1");

            case 2 -> System.out.println("Value is 2");

            default -> System.out.println("Invalid Value");
        }

        int result = switch (value) {
            case 1 ->
                1;
            case 2 ->
                2;
            default ->
                0;
        };

        System.out.println("Result :" + result);

        // int day = 9;

        // switch (day) {
        // case 1:
        // System.out.println("Monday");
        // break;
        // case 2:
        // System.out.println("Tuesday");
        // break;
        // case 3:
        // System.out.println("Wednsday");
        // break;
        // case 4:
        // System.out.println("Thrusday");
        // break;
        // case 5:
        // System.out.println("Friday");
        // break;
        // case 6:
        // System.out.println("Saturday");
        // break;
        // case 7:
        // System.out.println("Sunday");
        // break;
        // default:
        // System.out.println("Invalid Day");

        /*  */

    }

}
