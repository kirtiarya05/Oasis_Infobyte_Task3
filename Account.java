import java.util.ArrayList;
import java.util.List;

public class Account {
    private String accountHolder;
    private double balance;
    private List<Transaction> history;

    public Account(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.history = new ArrayList<>();
        addTransaction("Initial", initialBalance, "Initial Deposit");
    }

    public double getBalance() { return balance; }

    public void deposit(double amount) {
        balance += amount;
        addTransaction("Deposit", amount, "Added to balance");
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        addTransaction("Withdraw", amount, "Withdrawn from ATM");
        return true;
    }

    public void addTransaction(String type, double amount, String description) {
        history.add(new Transaction(type, amount, description));
    }

    public List<Transaction> getHistory() {
        return history;
    }
}
