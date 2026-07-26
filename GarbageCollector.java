class Demo {
    int id;

    Demo(int id) {
        this.id = id;

    }
}

public class GarbageCollector {
    public static void main(String[] args) {
        Demo obj = new Demo(1);
        Demo obj2 = new Demo(2);

        obj = null; // making object to enable garbage collector
        System.gc(); // Requesting JVM to run garbage collector
        System.out.println("Program is Still Running");

    }
}
