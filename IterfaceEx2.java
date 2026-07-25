interface VehicalStart {

    public void start();
}

interface VehicalStop {

    public void stop();
}

class Car implements VehicalStart, VehicalStop {

    @Override
    public void start() {
        System.out.println("Car is started");
    }
    
    @Override
    public void stop() {
        System.out.println("Car is stopped");
    }
}

public class IterfaceEx2 {
    public static void main(String[] args) {

        VehicalStart st = new Car();
        st.start();

        VehicalStop stp = new Car();
        stp.stop();

    }
}
