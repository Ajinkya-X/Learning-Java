import java.util.Scanner;

public class Largestof3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 1st number : ");
        int a = sc.nextInt();

        System.out.println("Enter 2nd number : ");
        int b = sc.nextInt();

        System.out.println("Enter 3rd number : ");
        int c = sc.nextInt();

        if (a > b && a > c) {
            System.out.println("Largest = " + a);
        } else if (b > c) {
            System.out.println("Largest =" + b);
        } else {
            System.out.println("Largest =" + c);
        }
    }
}