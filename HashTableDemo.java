import java.util.Hashtable;

public class HashTableDemo {
    public static void main(String[] args) {

        Hashtable<Integer, String> htable = new Hashtable<>();
        htable.put(101, "Ajinkya");
        htable.put(102, "Mahesh");
        htable.put(103, "Pranav");
        htable.put(104, "Abhay");

        System.out.println(htable);

        System.out.println(htable.get(103));
        System.out.println(htable.containsKey(104));

        for (Integer elem : htable.keySet()) {
            System.out.println(elem + ":" + htable.get(elem));
        }

    }
}
