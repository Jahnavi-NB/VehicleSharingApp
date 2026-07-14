abstract class Vehicle {

    String vehicleNumber;
    String fuelType;
    Driver driver;

    Vehicle(String vehicleNumber, String fuelType, Driver driver) {
        this.vehicleNumber = vehicleNumber;
        this.fuelType = fuelType;
        this.driver = driver;
    }

    abstract double calculateFare(double distance);


    void displayDetails() {

        System.out.println("\n--- Vehicle Details ---");
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Fuel Type: " + fuelType);

        driver.displayDriverDetails();
    }


    void startRide() {
        System.out.println("Ride started");
    }


    void endRide() {
        System.out.println("Ride ended");
    }
}