class Counter {
    int count = 0;

    synchronized void increment() {
        count++;
    }
}

public class WithSyncronizationEx1 {
    public static void main(String[] args) throws Exception {
        Counter counter = new Counter();

        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                counter.increment();
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 10000; i++) {
                counter.increment();
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Final Count: " + counter.count);

    }

}
