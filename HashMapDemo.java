import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Ajinkya");
        map.put(2, "Ronaldo");
        map.put(3, "Rodri");
        map.put(4, "Federico");
        System.out.println(map);

        System.out.println(map.get(2));
        System.out.println(map.containsKey(3));

        // map.remove(4);

        for (Integer elem : map.keySet()) {
            System.out.println(elem + ":" + map.get(elem));
        }

        map.clone();
        System.out.println(map);

        map.clear();
        System.out.println(map);
    }
}
