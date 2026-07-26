class Outer {

    void show() {

        class Inner {
            int y = 5;

            void display() {
                System.out.println("Value of Y :" + y);
            }

        }
        Inner inner = new Inner();
        inner.display();

    }

}

public class InnerClassEx2 {
    public static void main(String[] args) {
        Outer outer = new Outer();
        outer.show();
    }
}
