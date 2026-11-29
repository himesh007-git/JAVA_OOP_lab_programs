import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean[] seats = new boolean[5]; 

    void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > 5) {
            throw new IllegalArgumentException("Invalid seat number! Choose between 1 and 5.");
        }
        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked!");
        }
        seats[seatNumber - 1] = true;
        System.out.println("Seat " + seatNumber + " reserved successfully.");
    }
}

public class RailwayDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation res = new Reservation();

        try {
            res.reserveSeat(2);
        } catch (Exception e) {}

        try {
            System.out.print("Enter seat number to book (1-5): ");
            int seatNo = sc.nextInt();
            res.reserveSeat(seatNo);
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid integer.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (SeatAlreadyBookedException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction process completed.");
            sc.close();
        }
    }
}
