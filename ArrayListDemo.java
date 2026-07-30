import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {

        ArrayList<String> name = new ArrayList<>();
        name.add("Ronaldo");
        name.add("Neymar Jr");
        name.add("Muler");
        name.add("Toni Kross");

        System.out.println(name);
        name.remove("Muler");
        System.out.println(name.get(2));

    }
}
