class Parent {
    Parent() {
        System.out.println("Parent Class Constructor");
    }
}

class Child extends Parent {
    Child() {
        super();
        System.out.println("Child Class Constructor");
    }

}

public class SuperExample2 {
    public static void main(String[] args) {
        Child obj = new Child();
    }

}
