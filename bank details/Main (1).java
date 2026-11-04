import transaction.Account;
import report.TransactionReport;

public class Main {
    public static void main(String[] args) {
        System.out.println("Initializing account...");
        Account myAccount = new Account("ACT-987654", 500.00);

        TransactionReport report = new TransactionReport();

        report.generateSummary(myAccount);

        System.out.println("\n--- Performing Deposit ---");
        myAccount.deposit(250.50);
        
        System.out.println("\n--- Performing Withdrawal ---");
        myAccount.withdraw(100.00);

        System.out.println("\n--- Performing Overdraft Attempt ---");
        myAccount.withdraw(800.00);

        report.generateSummary(myAccount);
    }
}
