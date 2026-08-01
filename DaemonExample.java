class BackgroundTask extends Thread {

    public void run() {
        while (true) {
            System.out.println("Background Task Running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class DaemonExample {

    public static void main(String[] args) {

        BackgroundTask t1 = new BackgroundTask();
        t1.setDaemon(true); // Set as daemon thread

        t1.start();

        System.out.println("Main Thread Started");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Main Thread Finished");
    }
}