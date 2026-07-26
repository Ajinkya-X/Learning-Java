class Outer {
    private int x = 10;

    class Inner {
        int y = 5;

        void display() {
            System.out.println("Value of X :" + x);
            System.out.println("Value of Y :" + y);
        }

    }

}

public class InnerClassEx {
    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        inner.display();

    }
}
