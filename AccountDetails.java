class AccountDetails {

    public static void display(Account acc) {

        if (acc == null) {
            System.out.println("Account not found");
            return;
        }

        System.out.println("\n====== ACCOUNT DETAILS ======");
        System.out.println("Account Holder Name : " + acc.user.getName());
        System.out.println("Account Number : " + acc.getAccountNumber());
        System.out.println("Balance         : " + acc.getBalance());

        // System.out.println("Account Holder : " + acc.getUser().getName());
        // System.out.println("Balance        : " + acc.getBalance());

        if (acc instanceof SavingsAccount) {
            System.out.println("Account Type   : SAVINGS");
        } else if (acc instanceof CurrentAccount) {
            System.out.println("Account Type   : CURRENT");
        }

        System.out.println("==============================\n");
    }
}