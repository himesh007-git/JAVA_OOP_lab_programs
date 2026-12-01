import java.util.Scanner;

class NotEligibleForExamException extends Exception {
    public NotEligibleForExamException(String message) {
        super(message);
    }
}

public class ExamEligibility {
    public static void checkEligibility(int marks) throws NotEligibleForExamException {
        if (marks < 40) {
            throw new NotEligibleForExamException("Not Eligible for Examination");
        } else {
            System.out.println("Eligible for Examination.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student's internal marks: ");
        int marks = sc.nextInt();

        try {
            checkEligibility(marks);
        } catch (NotEligibleForExamException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
