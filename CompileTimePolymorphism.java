class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public double add(double a, double b, double c) {
        return a + b + c;

    }
}

public class CompileTimePolymorphism {
    public static void main(String[] args) {
        Calculator calculate = new Calculator();

        int intSum = calculate.add(5, 3);
        System.out.println("Sum of integers: " + intSum);

        double doubleSum = calculate.add(5.5, 3.3);
        System.out.println("Sum of doubles: " + doubleSum);

        double tripleSum = calculate.add(5.5, 3.3, 2.1);
        System.out.println("Sum of three doubles: " + tripleSum);

        int sumvargs = calculate.add(2, 3, 5);
        System.out.println("Sum of Varargs: " + sumvargs);
    }
}
