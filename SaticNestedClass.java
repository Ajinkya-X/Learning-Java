class Outer {
    static int data = 10;

    static class inner {
        void display() {
            System.out.println("Data is : " + data);
        }
    }
}

public class SaticNestedClass {
    public static void main(String[] args) {
        Outer.inner obj = new Outer.inner();
        obj.display();

    }
}
