import java.util.Random;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    BankService bank = new BankService();

    // System.out.print("Enter your name: ");
    // String name = sc.nextLine();

    // User user = new User(1, name);

    while (true) {

      System.out.println("\n====== BANKING SYSTEM ======");
      System.out.println("1.  Create Account");
      System.out.println("2.  Deposit");
      System.out.println("3.  Withdraw");
      System.out.println("4.  Transfer");
      System.out.println("5.  Apply Loan");
      System.out.println("6.  View Transactions");
      System.out.println("7.  View Account Details");
      System.out.println("8.  View All Loans");
      System.out.println("9.  Approve Loan");
      System.out.println("10. Reject Loan");
      System.out.println("11. Delete Account");
      System.out.println("12. Exit");
      

      System.out.print("Choose option: ");
      int choice = sc.nextInt();

      switch (choice) {

        case 1:
          sc.nextLine();

          System.out.print("Enter Your Name: ");
          String name = sc.nextLine();

          System.out.print("Enter Account Type (SAVINGS/CURRENT): ");
          String type = sc.next();

          System.out.print("Enter Account Number: ");
          String accNo = sc.next();

          User user = new User(new Random().nextInt(1000), name);

          bank.createAccount(type, accNo, user);
          break;

        case 2:
          System.out.print("Enter Account Number: ");
          String dAcc = sc.next();

          System.out.print("Enter Amount: ");
          double dAmt = sc.nextDouble();

          bank.deposit(dAcc, dAmt);
          break;

        case 3:
          System.out.print("Enter Account Number: ");
          String wAcc = sc.next();

          System.out.print("Enter Amount: ");
          double wAmt = sc.nextDouble();

          bank.withdraw(wAcc, wAmt);
          break;

        case 4:
          System.out.print("From Account: ");
          String from = sc.next();

          System.out.print("To Account: ");
          String to = sc.next();

          System.out.print("Amount: ");
          double tAmt = sc.nextDouble();

          bank.transfer(from, to, tAmt);
          break;

          case 5:
            System.out.print("Enter Account Number: ");
            String loanAcc = sc.next();

            System.out.print("Loan Amount: ");
            double lAmt = sc.nextDouble();

            System.out.print("Tenure (months): ");
            int tenure = sc.nextInt();

            System.out.print("Interest Rate: ");
            double rate = sc.nextDouble();

            bank.applyLoan(loanAcc, lAmt, tenure, rate);
            break;

        case 6:
            System.out.print("Enter Account Number: ");
            String tAcc = sc.next();
            bank.showTransactionsByAccount(tAcc);
            break;

        case 7:
          System.out.print("Enter Account Number: ");
          String vAcc = sc.next();
          bank.viewAccountDetails(vAcc);
          break;

        case 8:
          bank.viewLoans();
          break;

        case 9:
          bank.viewLoans();

          System.out.print("Enter Loan Index to Approve: ");
          int approveIndex = sc.nextInt();

          bank.approveLoan(approveIndex);
          break;

        case 10:
          bank.viewLoans(); // show list first

          System.out.print("Enter Loan Index to Reject: ");
          int rejectIndex = sc.nextInt();

          bank.rejectLoan(rejectIndex);
          break;

        case 11:
          System.out.print("Enter Account Number to Delete: ");
          String delAcc = sc.next();

          bank.deleteAccount(delAcc);
          break;

        case 12:
          System.out.println("Thank you for using Banking System");
          sc.close();
          System.exit(0);      

        default:
          System.out.println("Invalid choice");
      }
    }
  }
}