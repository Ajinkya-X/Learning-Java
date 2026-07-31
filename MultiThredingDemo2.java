class Task1 extends Thread {
    public void run() {
        System.out.println("Thread 1 is running...");
    }
}

class Task2 extends Thread {
    public void run() {
        System.out.println("Thread 2 is running...");
    }
}

class Task3 extends Thread {
    public void run() {
        System.out.println("Thread 3 is running...");
    }
}

public class MultiThredingDemo2 {
    public static void main(String[] args) {
        Task1 t1 = new Task1();
        Task2 t2 = new Task2();
        Task3 t3 = new Task3();

        t1.start();
        System.out.println(t1.getName());
        t2.start();
        System.out.println(t2.getName());
        t3.start();
        System.out.println(t3.getName());

        // Thread t = new Thread("FCT");
        // System.out.println(t.getName());

    }
}
