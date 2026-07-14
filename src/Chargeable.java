interface Chargeable {
    void chargeBattery();
}

class ElectricCab extends Cab implements Chargeable {
    ElectricCab(String vehicleNumber,
                String fuelType,
                Driver driver,
                String carType,
                String acType) {
        super(vehicleNumber,
                fuelType,
                driver,
                carType,
                acType);
    }

    @Override
    public void chargeBattery() {
        System.out.println("Electric Cab is charging...");
    }
    @Override
    double calculateFare(double distance) {
        return distance * 22;
    }
}