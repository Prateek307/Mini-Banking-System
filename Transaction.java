import java.time.LocalDateTime;

class Transaction {

    private String type;        // DEPOSIT / WITHDRAW / TRANSFER
    private double amount;
    private String fromAccount;
    private String toAccount;
    private LocalDateTime timestamp;

    public Transaction(String type, double amount, String fromAccount, String toAccount) {
        this.type = type;
        this.amount = amount;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.timestamp = LocalDateTime.now();
    }

    // ✅ Getters (IMPORTANT)
    public String getFromAccount() {
        return fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // ✅ Print method
    public void print() {
        System.out.println("--------------------------------------------------");
        System.out.println("Type       : " + type);
        System.out.println("Amount     : " + amount);
        System.out.println("From Acc   : " + (fromAccount == null ? "-" : fromAccount));
        System.out.println("To Acc     : " + (toAccount == null ? "-" : toAccount));
        System.out.println("Time       : " + timestamp);
        System.out.println("--------------------------------------------------");
    }
}