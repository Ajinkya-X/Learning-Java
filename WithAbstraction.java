abstract class vehicle {
    int NOofwheels;

    void displayTyre() {
        System.out.println("Vehical has " + NOofwheels + " Wheels");
    }

    abstract void start();

}

class car extends vehicle {
    void start() {
        System.out.println("Car is Starts with Button");
    }

}

class bike extends vehicle {
    void start() {
        System.out.println("Bike is Starts with Key");
    }

}

public class WithAbstraction {
    public static void main(String[] args) {

        vehicle c = new car();
        c.NOofwheels = 4;
        c.displayTyre();
        c.start();

        vehicle b = new bike();
        b.NOofwheels = 2;
        b.displayTyre();
        b.start();

    }
}
