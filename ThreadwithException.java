class MyTask extends Thread {

    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Child Thread: " + i);

            try {
                Thread.sleep(500); // Sleep for 500 milliseconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class ThreadwithException {
    public static void main(String[] args) throws InterruptedException {
        MyTask t1 = new MyTask();
        t1.start();

        t1.join(1000); // Wait for 1000 milliseconds (1 second)

        for (int i = 1; i <= 3; i++) {
            System.out.println("Main Thread: " + i);
        }

    }

}
