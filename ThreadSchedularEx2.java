class MyTask implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName() + " Running");
        }
    }
}

public class ThreadSchedularEx2 {
    public static void main(String[] args) {
        MyTask task = new MyTask();

        Thread t1 = new Thread(task, "Emp-1");
        Thread t2 = new Thread(task, "Emp-2");
        t1.setPriority(Thread.MAX_PRIORITY);
        t1.start();
        t2.start();

    }
}
