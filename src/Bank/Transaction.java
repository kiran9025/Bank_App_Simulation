package Bank;

import java.time.LocalDateTime;

public class Transaction {
    public enum TransactionType {
        DEPOSIT("Deposit"),
        WITHDRAW("Withdraw");

        private final String type;

        TransactionType(String type) {
            this.type = type;
        }

        public String getType() {
            return type;
        }
    }

    private final TransactionType type;
    private final double amount;
    private final LocalDateTime dateTime;

    public Transaction(TransactionType type, double amount) {
        this.type = type;
        this.amount = amount;
        this.dateTime = LocalDateTime.now(); // capture time at creation
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s of ₹%.2f",
                dateTime, type.getType(), amount);
    }
}