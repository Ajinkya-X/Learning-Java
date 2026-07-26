enum Day {
    Sunday,
    Monday,
    Tuesday,
    Wednesday,
    Thursday,
    Friday,
    Saturday
}

public class EnumExample {
    public static void main(String[] args) {

        Day today = Day.Wednesday;
        // System.out.println("Today is " + today);

        switch (today) {
            case Monday:
                System.out.println("Today is satrt of week");

            case Friday:
                System.out.println("Weekend is near");
            case Saturday:
                System.out.println("Towmmarow is Weekend");
            case Sunday:
                System.out.println("Today is weekend");
            default:
                System.out.println("Normal Day");
        }

    }
}
