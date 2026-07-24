//PARENT CLASS
class Account {
    String AccountHolderName;
    double balance;

    void deposit(double amount) {
        balance += amount;
        System.out.println(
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

class CurrentAccount extends Account {
    double overdraftingLimit;

    void withdraw(double amount) {
        if (balance + overdraftingLimit >= amount) {
            balance -= amount;
            System.out.println("Withdrawn :" + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Insufficient Funds");
        }
    }
}

public class herarchicalINHERIT {
    public static void main(String[] args) {

        SavingAccount sa = new SavingAccount();
        sa.AccountHolderName = "Ajinkya Bhosale";
        sa.balance = 70000;
        sa.interestRate = 5;

        sa.deposit(2000);
        sa.applyInterest();// 51000

        CurrentAccount ca = new CurrentAccount();
        ca.AccountHolderName = "Ajinkya Bhosale";
        ca.balance = 50000;
        ca.overdraftingLimit = 5000;

        ca.deposit(2000);
        ca.withdraw(53000);

    }
}
