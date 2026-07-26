import java.util.Scanner;

abstract class Payment {

    public abstract void processPayment(double amount);

    public abstract void generateReceipt();
}

class CreditCard extends Payment {

    private final String cardNumber;

    public CreditCard(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Process Credit Card Payment $ " + amount + " using card number " + cardNumber);
    }

    @Override
    public void generateReceipt() {
        System.out.println("Generated Credit Card Receipt. ");
    }
}

class Upi extends Payment {

    private String upiID;

    public Upi(String upiID) {
        this.upiID = upiID;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Process Upi Payment $ " + amount + " using Upi ID : " + upiID);
    }

    @Override
    public void generateReceipt() {
        System.out.println("Generated Upi Receipt. ");
    }
}

class Netbanking extends Payment {

    private final String userID;

    public Netbanking(String userID) {
        this.userID = userID;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Process Netbanking Payment $ " + amount + " using User ID : " + userID);
    }

    @Override
    public void generateReceipt() {
        System.out.println("Generated Netbanking Receipt. ");
    }
}

class PaymentService {
    private final Payment payment;

    public PaymentService(Payment payment) {
        this.payment = payment;
    }

    public void executePayment(double amount) {
        payment.processPayment(amount);
        payment.generateReceipt();
    }
}

public class PaymentGateWayUsingAbstract { // ** PaymentGateway Example with Interface **
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Select PAYMENT METHOD : 1.Credit card  2.UPI  3.NetBanking");

        int choice = sc.nextInt();

        System.out.println("Please enter the amount to be paid: ");
        double amount = sc.nextDouble();

        sc.nextLine(); // Consume the newline character

        Payment payment;

        switch (choice) {

            case 1:
                System.out.println("Enter credit card number: ");
                String cardNumber = sc.nextLine();
                payment = new CreditCard(cardNumber);
                break;

            case 2:
                System.out.println("Enter UPI ID: ");
                String upiId = sc.nextLine();
                payment = new Upi(upiId);
                break;

            case 3:
                System.out.println("Enter net banking user ID: ");
                String userId = sc.nextLine();
                payment = new Netbanking(userId);
                break;

            default:
                System.out.println("Invalid Choice");
                sc.close();
                return;
        }

        PaymentService paymentService = new PaymentService(payment);
        paymentService.executePayment(amount);

        sc.close();

    }

}
