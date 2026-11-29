package reports;
import transaction.Account;

public class ReportGenerator {
    public void generateReport(Account acc) {
        System.out.println("\n--- Transaction Report ---");
        System.out.println("Account Number : " + acc.accountNumber);
        System.out.println("Current Balance: Rs." + acc.balance);
    }
}
