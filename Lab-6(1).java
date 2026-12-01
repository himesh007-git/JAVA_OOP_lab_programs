import java.util.Scanner;

class LoanRejectedException extends Exception {
    public LoanRejectedException(String message) {
        super(message);
    }
}

class BankLoanValidation {
    public static void validateLoan(double salary) throws LoanRejectedException {
        if (salary < 15000) {
            throw new LoanRejectedException("Loan Application Rejected: Monthly salary is below Rs. 15,000.");
        } else {
            System.out.println("Loan Application Approved!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter applicant's monthly salary (in Rs.): ");
        double salary = sc.nextDouble();

        try {
            validateLoan(salary);
        } catch (LoanRejectedException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
