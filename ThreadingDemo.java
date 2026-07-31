class MyTask extends Thread {

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName() + " Running");
        }
    }

}

public class ThreadingDemo {
    public static void main(String[] args) {
        MyTask t1 = new MyTask();
        t1.start();

        MyTask t2 = new MyTask();
        t2.start();

    }
}
