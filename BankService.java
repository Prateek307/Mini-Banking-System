import java.util.*;

class BankService {

    private Map<String, Account> accounts = new HashMap<>();
    private List<Transaction> transactions = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    // View account details
    public void viewAccountDetails(String accNo) {
        Account acc = accounts.get(accNo);
        AccountDetails.display(acc);
    }

    // ✅ Create Account
    public void createAccount(String type, String accNo, User user) {

        if (accounts.containsKey(accNo)) {
            System.out.println("Account already exists");
            return;
        }

        Account acc;

        if (type.equalsIgnoreCase("SAVINGS")) {
            acc = new SavingsAccount(accNo, user);
        } else if (type.equalsIgnoreCase("CURRENT")) {
            acc = new CurrentAccount(accNo, user);
        } else {
            System.out.println("Invalid account type");
            return;
        }

        accounts.put(accNo, acc);
        System.out.println("Account Created Successfully");
    }

    // ✅ Deposit
    public void deposit(String accNo, double amount) {

        Account acc = accounts.get(accNo);

        if (acc == null) {
            System.out.println("Account not found");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        acc.deposit(amount);
        transactions.add(new Transaction("DEPOSIT", amount, accNo, null));

        System.out.println("Updated Balance: " + acc.getBalance());
    }

    // ✅ Withdraw
    public void withdraw(String accNo, double amount) {

        Account acc = accounts.get(accNo);

        if (acc == null) {
            System.out.println("Account not found");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        double before = acc.getBalance();

        acc.withdraw(amount);

        // Only record if successful
        if (acc.getBalance() != before) {
            transactions.add(new Transaction("WITHDRAW", amount, accNo, null));
            System.out.println("Updated Balance: " + acc.getBalance());
        }
    }

    // ✅ Transfer (SAFE VERSION )
    public void transfer(String from, String to, double amount) {

        Account acc1 = accounts.get(from);
        Account acc2 = accounts.get(to);

        if (acc1 == null || acc2 == null) {
            System.out.println("One or both accounts not found");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        double before = acc1.getBalance();

        acc1.withdraw(amount);

        // If withdraw failed → stop
        if (acc1.getBalance() == before) {
            System.out.println("Transfer failed");
            return;
        }

        acc2.deposit(amount);

        transactions.add(new Transaction("TRANSFER", amount, from, to));

        System.out.println("Transfer Successful");
        System.out.println("From Balance: " + acc1.getBalance());
        System.out.println("To Balance: " + acc2.getBalance());
    }

    // ✅ Show Transactions
    public void showTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No transactions found");
            return;
        }

        for (Transaction t : transactions) {
            t.print();
        }
    }

    // ✅ View Account Details
    public void viewAccount(String accNo) {

        Account acc = accounts.get(accNo);

        if (acc == null) {
            System.out.println("Account not found");
            return;
        }

        System.out.println("------ Account Details ------");
        System.out.println("Account No: " + acc.getAccountNumber());
        System.out.println("Balance   : " + acc.getBalance());
        System.out.println("-----------------------------");
    }

    // ✅ Apply Loan
    public void applyLoan(String accNo, double amount, int tenure, double rate) {

        Account acc = accounts.get(accNo);

        if (acc == null) {
            System.out.println("Account not found");
            return;
        }

        if (amount <= 0 || tenure <= 0 || rate <= 0) {
            System.out.println("Invalid loan details");
            return;
        }

        Loan loan = new Loan(amount, tenure, rate, acc); // ✅ link here
        loans.add(loan);

        System.out.println("Loan Applied Successfully");
        System.out.println("Account: " + acc.getAccountNumber());
        System.out.println("EMI: " + loan.calculateEMI());
    }

    // ✅ View All Loans
    public void viewLoans() {

        if (loans.isEmpty()) {
            System.out.println("No loans found");
            return;
        }

        for (int i = 0; i < loans.size(); i++) {
            Loan l = loans.get(i);

            System.out.println(i + " -> Acc: " + l.getAccount().getAccountNumber() +
                    ", Amount: " + l.amount +
                    ", EMI: " + l.calculateEMI() +
                    ", Status: " + l.status);
        }
    }

    // ✅ Manager Actions
    public void approveLoan(int index) {

        if (index < 0 || index >= loans.size()) {
            System.out.println("Invalid loan index");
            return;
        }

        loans.get(index).status = "APPROVED";
        System.out.println("Loan Approved");
    }

    public void rejectLoan(int index) {

        if (index < 0 || index >= loans.size()) {
            System.out.println("Invalid loan index");
            return;
        }

        loans.get(index).status = "REJECTED";
        System.out.println("Loan Rejected");
    }

    // delete an account
    public void deleteAccount(String accNo) {

        Account acc = accounts.get(accNo);

        if (acc == null) {
            System.out.println("Account not found");
            return;
        }

        // Check if balance is not zero
        if (acc.getBalance() > 0) {
            System.out.println("Cannot delete account with non-zero balance");
            return;
        }

        // Check if loan exists for this account
        for (Loan loan : loans) {
            if (loan.getAccount().getAccountNumber().equals(accNo)
                    && loan.status.equals("PENDING")) {

                System.out.println("Cannot delete account with active loan");
                return;
            }
        }

        // ✅ Remove account
        accounts.remove(accNo);

        System.out.println("Account deleted successfully");
    }

    // Show transaction by Account
    public void showTransactionsByAccount(String accNo) {

        if (!accounts.containsKey(accNo)) {
            System.out.println("Account not found");
            return;
        }

        boolean found = false;

        for (Transaction t : transactions) {

            if ((t.getFromAccount() != null && t.getFromAccount().equals(accNo)) ||
                    (t.getToAccount() != null && t.getToAccount().equals(accNo))) {

                t.print();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No transactions found for this account");
        }
    }
}