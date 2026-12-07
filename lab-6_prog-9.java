class BusReservation {
    boolean seatAvailable = true;

    // Without synchronization
    void bookSeat(String name) {
        if (seatAvailable) {
            System.out.println(name + " is checking the seat...");
            try {
                Thread.sleep(100);
            } catch (Exception e) {}

            seatAvailable = false;
            System.out.println(name + " booked the seat.");
        } else {
            System.out.println(name + " failed. Seat unavailable.");
        }
    }

    // With synchronization
    synchronized void bookSeatSync(String name) {
        if (seatAvailable) {
            System.out.println(name + " is checking the seat...");
            seatAvailable = false;
            System.out.println(name + " booked the seat.");
        } else {
            System.out.println(name + " failed. Seat unavailable.");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("Without Synchronization:");
        BusReservation bus1 = new BusReservation();

        Thread t1 = new Thread(() -> bus1.bookSeat("Customer 1"));
        Thread t2 = new Thread(() -> bus1.bookSeat("Customer 2"));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {}

        System.out.println("\nWith Synchronization:");
        BusReservation bus2 = new BusReservation();

        Thread t3 = new Thread(() -> bus2.bookSeatSync("Customer 1"));
        Thread t4 = new Thread(() -> bus2.bookSeatSync("Customer 2"));

        t3.start();
        t4.start();
    }
}
