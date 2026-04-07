abstract class Account {
    protected String accountNumber;
    protected double balance;
    protected User user;

    public Account(String accNo, User user) {
        this.accountNumber = accNo;
        this.user = user;
        this.balance = 0;
    }

    public abstract void withdraw(double amount);

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public User getUser() {
    return user;
    }
}