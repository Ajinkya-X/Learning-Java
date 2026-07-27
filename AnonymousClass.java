interface OuterInterface {

    void show();
}

public class AnonymousClass {
    public static void main(String[] args) {

        OuterInterface out = new OuterInterface() {
            @Override
            public void show() {
                System.out.println("Showing from anonymous inter class");
            }
        };
        out.show();

    }
}
