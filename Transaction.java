import java.util.Date;

public class Transaction {
    private String type;
    private double amount;
    private Date timestamp;
    private String description;

    public Transaction(String type, double amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.timestamp = new Date();
    }

    @Override
    public String toString() {
        return String.format("[%s] %-10s: $%-8.2f | %s", timestamp.toString(), type, amount, description);
    }
}
