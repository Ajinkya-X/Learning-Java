class Dog {
    String name;

    public int bark() {
        System.out.println(name + " is barking");
        return 0;
    }
}

public class Object1 {
    public static void main(String[] args) {
        Dog obj = new Dog();
        obj.name = "Rocky";
        obj.bark();
        System.out.println("Dog name is " + obj.name);
    }
}
