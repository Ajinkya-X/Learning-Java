interface Vehical {

    public void start();

    public void stop();

    // default void stop() {
    // System.out.println("Vehical is Stopping");

    // } **We also can give Default values**
}

class Car implements Vehical {

    @Override
    public void start() {
        System.out.println("Car is started");
    }

    @Override
    public void stop() {
        System.out.println("Car is stopped");
    }

}

public class IterfaceEx1 {
    public static void main(String[] args) {
        Vehical c = new Car();
        c.start();
        c.stop();

    }
}
