package banking;

import java.time.LocalDate;

public class Activity {

    private final String type;
    private final double amount;
    private final LocalDate date;

    public Activity(String type, double amount) {

        if (!"deposit".equals(type) && !"withdraw".equals(type)) {
            throw new IllegalArgumentException("Invalid transaction type");
        }

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive and finite");
        }

        this.type = type;
        this.amount = amount;
        this.date = LocalDate.now();
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return type + " | £" + String.format("%.2f", amount)
                + " | " + date;
    }
}
import java.time.LocalDateTime;

public class Activity {
    private final String type;
    private final double amount;
    private final LocalDateTime date;

    public Activity(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }

    public String getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getDate() { return date; }

    @Override
    public String toString() {
        return date + " | " + type + " | £" + amount;
    }
}
