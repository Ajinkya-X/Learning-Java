class demo {

    static {
        System.out.println("Static Block");
    }
}

public class StaticInstanceEx {
    public static void main(String[] args) {
        demo obj = new demo();
        System.out.println("Main Method");

    }
}
