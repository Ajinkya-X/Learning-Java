class Parent {

    String name = "Parent Class";
    String name1 = "Parent Class 1";
}

class Child extends Parent {

    String name = "Child Class";

    void display() {
        System.out.println(name);
        System.out.println(name);
        System.out.println(super.name);
    }

}

public class SuperExample {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
    }
}
