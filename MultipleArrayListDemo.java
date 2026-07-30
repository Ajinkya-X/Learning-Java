import java.util.ArrayList;

public class MultipleArrayListDemo {
    public static void main(String[] args) {

        // Create 3 ArrayLists
        ArrayList<String> list1 = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<String> list3 = new ArrayList<>();

        // add()
        list1.add("Apple");
        list1.add("Banana");
        list1.add("Mango");

        list2.add("Potato");
        list2.add("Tomato");
        list2.add("Onion");

        System.out.println("List1: " + list1);
        System.out.println("List2: " + list2);

        // addAll()
        list3.addAll(list1);
        list3.addAll(list2);
        System.out.println("\nList3 (Combined): " + list3);

        // get()
        System.out.println("\nFirst Element of List1: " + list1.get(0));

        // set()
        list1.set(1, "Orange");
        System.out.println("After set() List1: " + list1);

        // remove()
        list2.remove("Onion");
        System.out.println("After remove() List2: " + list2);

        // contains()
        System.out.println("\nList1 contains Mango: " + list1.contains("Mango"));

        // size()
        System.out.println("Size of List3: " + list3.size());

        // indexOf()
        System.out.println("Index of Tomato in List3: " + list3.indexOf("Tomato"));

        // for-each loop
        System.out.println("\nElements of List3:");
        for (String item : list3) {
            System.out.println(item);
        }

        // isEmpty()
        System.out.println("\nIs List3 Empty? " + list3.isEmpty());

        // clear()
        list3.clear();
        System.out.println("After clear() List3: " + list3);

        // isEmpty() after clear
        System.out.println("Is List3 Empty Now? " + list3.isEmpty());
    }
}