interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        } else {
            return (2 * 20) + ((parkingHours - 2) * 10);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle No: " + vehicleNumber + " | Type: " + vehicleType + 
                           " | Hours: " + parkingHours + " | Total Charge: Rs." + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        } else {
            return (2 * 50) + ((parkingHours - 2) * 30);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("Vehicle No: " + vehicleNumber + " | Type: " + vehicleType + 
                           " | Hours: " + parkingHours + " | Total Charge: Rs." + calculateCharge());
    }
}

public class ParkingDemo {
    public static void main(String[] args) {
        ParkingCharge ref;

        ref = new TwoWheeler("KA-01-AB-1234", 4);
        ref.displayParkingDetails();

        ref = new FourWheeler("KA-05-XY-9876", 3);
        ref.displayParkingDetails();
    }
}
