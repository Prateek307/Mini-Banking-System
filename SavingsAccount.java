class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 1000;

    public SavingsAccount(String accNo, User user) {
        super(accNo, user);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if (balance - amount < MIN_BALANCE) {
            System.out.println("Cannot withdraw. Minimum balance of 1000 must be maintained");
            return;
        }

        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }
}