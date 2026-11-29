import transaction.Account;
import reports.ReportGenerator;

public class BankMain {
    public static void main(String[] args) {
        Account acc = new Account(5001, 1000.0);
        acc.deposit(500.0);
        acc.withdraw(300.0);

        ReportGenerator report = new ReportGenerator();
        report.generateReport(acc);
    }
}
