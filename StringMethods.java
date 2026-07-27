public class StringMethods {
    public static void main(String[] args) {

        String str = "Ajinkya";

        System.out.println("Length of String is " + str.length());
        System.out.println("Uppercas " + str.toUpperCase());
        System.out.println("Lowercasse " + str.toLowerCase());
        System.out.println(str.substring(3));
        System.out.println(str.replace("A", "X"));
        System.out.println("Trim " + str.trim() + "'");
        System.out.println(str.contains("in"));
        System.out.println(str.charAt(3));
    }
}
