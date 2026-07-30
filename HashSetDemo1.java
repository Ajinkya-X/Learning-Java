import java.util.HashSet;

public class HashSetDemo1 {
    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();
        set.add("Roman");
        set.add("Roman");
        set.add("Seth");
        set.add("Dean");

        System.out.println(set);

    }
}
