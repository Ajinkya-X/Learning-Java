import java.util.*;

public class LambdaFunDemo3 {
    public static void main(String[] args) {

        List<String> list = new ArrayList<>();

        list.add("Mango");
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");

        list.sort((a, b) -> a.compareTo(b));

        System.out.println(list);
    }
}
