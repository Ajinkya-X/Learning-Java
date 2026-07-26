class BankAccount {
    private String accountNumber; // Encapsulation
    private double balance;

    public BankAccount(String accountNumber, double balance) { // Constructor
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdeaw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient Funds");
        }
    }
}

public class EncapsulationEX {
    public static void main(String[] args) {

        BankAccount ba = new BankAccount("033810091010", 2500);
        System.out.println("Account Number :" + ba.getAccountNumber());
        System.out.println("Initial Balance :" + ba.getBalance());

        ba.deposit(500);
        System.out.println("Balance after Deposit :" + ba.getBalance());

        ba.withdeaw(200);
        System.out.println("Balance after Withdraw :" + ba.getBalance());

    }
}
