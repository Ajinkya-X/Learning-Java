class Parent {

    String name = "Parent Class";
    String name1 = "Parent Class 1";
}

class Child extends Parent {

    String name = "Child Class";

    void display() {
        System.out.println(name);
        System.out.println(name1);
        System.out.println(super.name);// Use of Super Keyword to Access Parent class varibale
    }

}

public class SuperExample1 {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
    }
}
