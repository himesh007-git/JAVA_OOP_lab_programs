import java.util.Scanner;

class InsufficientAttendanceException extends Exception {
    public InsufficientAttendanceException(String message) {
        super(message);
    }
}

public class AttendanceValidation {
    public static void checkAttendance(double attendance) throws InsufficientAttendanceException {
        if (attendance < 75.0) {
            throw new InsufficientAttendanceException("Insufficient Attendance");
        } else {
            System.out.println("Attendance is sufficient. Eligible.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student's attendance percentage: ");
        double attendance = sc.nextDouble();

        try {
            checkAttendance(attendance);
        } catch (InsufficientAttendanceException e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
