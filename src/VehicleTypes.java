class Bike extends Vehicle {
    Bike() {
        super("KA01AB1234", "Rahul", "Electric", true, "DL12345");
    }
    @Override
    double calculateFare(double distance) {
        return distance * 10;
    }
}


class Auto extends Vehicle {
    Auto() {
        super("KA02CD5678", "Arun", "Diesel", true, "DL67890");
    }
    @Override
    double calculateFare(double distance) {
        return distance * 15;
    }
}


class Cab extends Vehicle {
    String carType;
    String acType;

    Cab(String vehicleNumber, String driverName, String fuelType,
        boolean licenseIssued, String licenseNumber,
        String carType, String acType) {

        super(vehicleNumber, driverName, fuelType, licenseIssued, licenseNumber);

        this.carType = carType;
        this.acType = acType;
    }
    @Override
    double calculateFare(double distance) {

        double rate;
        if (carType.equalsIgnoreCase("SUV")) {
            rate = 25;
        } else {
            rate = 20;
        }
        if (acType.equalsIgnoreCase("With AC")) {
            rate += 5;
        }
        return distance * rate;
    }

    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Car Type: " + carType);
        System.out.println("AC Option: " + acType);
    }
}