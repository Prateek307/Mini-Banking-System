class Loan {

    double amount;
    int tenure;
    double rate;
    String status;
    Account account;

    public Loan(double amount, int tenure, double rate, Account account) {
        this.amount = amount;
        this.tenure = tenure;
        this.rate = rate;
        this.status = "PENDING";
        this.account = account;
    }

    public double calculateEMI() {
        double r = rate / (12 * 100);
        return (amount * r * Math.pow(1 + r, tenure)) /
               (Math.pow(1 + r, tenure) - 1);
    }

    public Account getAccount() {
        return account;
    }
}