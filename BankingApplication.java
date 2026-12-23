
abstract class BankAccount {

    protected double balance;

    // Parent class constructor
    public BankAccount(double balance) {
        this.balance = balance;
    }

    // Common method inherited by all child classes
    public void checkBalance() {
        System.out.println("Current balance: " + balance);
    }

    // Common method inherited by all child classes
    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
        System.out.println("New balance: " + balance);
    }

    // Abstract method - each child must implement it
    public abstract void calculateInterest();
}


// Child class 1
class SavingsAccount extends BankAccount {

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public void calculateInterest() {
        System.out.println("Calculating savings interest");
    }
}


// Child class 2
class CurrentAccount extends BankAccount {

    public CurrentAccount(double balance) {
        super(balance);
    }

    @Override
    public void calculateInterest() {
        System.out.println("Calculating current account interest");
    }
}


// Child class 3
class BusinessAccount extends BankAccount {

    public BusinessAccount(double balance) {
        super(balance);
    }

    @Override
    public void calculateInterest() {
        System.out.println("Calculating business interest");
    }
}


// Main application
public class BankingApplication {

    // One common method to process all account types
    public static void processAccount(BankAccount account) {

        account.checkBalance();

        account.deposit(1000);

        account.calculateInterest();

        System.out.println("---------------------------");
    }

    public static void main(String[] args) {

        // Create three different account objects
        SavingsAccount savings = new SavingsAccount(5000);

        CurrentAccount current = new CurrentAccount(10000);

        BusinessAccount business = new BusinessAccount(20000);

        // Process all three using the same method
        processAccount(savings);

        processAccount(current);

        processAccount(business);
    }
}
