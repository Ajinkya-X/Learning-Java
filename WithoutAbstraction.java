class car {
    int NOofwheels = 4;

    void display() {
        System.out.println("Car has " + NOofwheels + " Wheels");
    }

    void start() {
        System.out.println("Car is Starting  with Button");
    }
}

class bike extends car {
    int NOofwheels = 2;

    void display() {
        // super.display();
        System.out.println("Bike has " + NOofwheels + " Wheels");
    }

    void start() {
        // super.start();
        System.out.println("Bike is Starting with Key");
    }
}

public class WithoutAbstraction {
    public static void main(String[] args) {
        bike b = new bike();
        b.display();
        b.start();

        car c = new car();
        c.display();
        c.start();

    }
}
