//PARENT CLASS
class Account {
    String AccountHolderName;
    double balance;

    void deposit(double amount) {
        balance += amount;
        System.out
                .println(
                        "AC Holder Name: " + AccountHolderName + " Deposited: " + amount + ", New Balance: " + balance);
    }
}

// DERIVED CLASS
class SavingAccount extends Account {
    double interestRate;

    void applyInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest Applied: " + interest
                + ", New Balance: " + balance);

    }
}

public class SingleInherit {
    public static void main(String[] args) {
        SavingAccount sa = new SavingAccount();
        sa.AccountHolderName = "Ajinkya Bhosale";
        sa.balance = 70000;
        sa.interestRate = 6;
        sa.deposit(2000);
        sa.applyInterest();
    }

}
