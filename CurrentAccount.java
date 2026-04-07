class CurrentAccount extends Account {

    private double overdraftLimit = 5000; // you can change

    public CurrentAccount(String accNo, User user) {
        super(accNo, user);
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        // balance + overdraft should cover withdrawal
        if (balance + overdraftLimit < amount) {
            System.out.println("Overdraft limit exceeded");
            return;
        }

        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }
}