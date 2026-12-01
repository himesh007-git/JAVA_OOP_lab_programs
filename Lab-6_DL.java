import java.util.Scanner;

class NotEligibleForLicenceException extends Exception {
    public NotEligibleForLicenceException(String message) {
        super(message);
    }
}

public class DrivingLicenceValidation {
    public static void checkAge(int age) throws NotEligibleForLicenceException {
        if (age < 18) {
            throw new NotEligibleForLicenceException("Not Eligible for Driving Licence");
        } else {
            System.out.println("Eligible for Driving Licence.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter applicant's age: ");
        int age = sc.nextInt();

        try {
            checkAge(age);
        } catch (NotEligibleForLicenceException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
