import java.util.ArrayList;

public class WrapperClass {

    public static void main(String[] args) {

        // Primitive Data Type -> Wrapper Class

        // byte -> Byte
        // short -> Short
        // int -> Integer
        // long -> Long
        // float -> Float
        // double -> Double
        // char -> Character
        // boolean -> Boolean

        // ArrayList<int> list = new ArrayList<>();

        Integer num = 100;
        System.out.println(num.compareTo(100));

        String age = "22";
        int intAge = Integer.parseInt(age);

        System.out.println(age + 5);
        System.out.println(intAge + 5);

    }

}