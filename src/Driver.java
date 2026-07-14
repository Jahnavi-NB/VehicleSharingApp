class Driver {
    String driverName;
    String licenseNumber;
    boolean licenseIssued;
    Driver(String driverName,
           String licenseNumber,
           boolean licenseIssued) {
        this.driverName = driverName;
        this.licenseNumber = licenseNumber;
        this.licenseIssued = licenseIssued;
    }

    void acceptRide() {
        System.out.println(driverName + " accepted the ride");
    }
    void rejectRide() {
        System.out.println(driverName + " rejected the ride");
    }

    void displayDriverDetails() {
        System.out.println("Driver Name: " + driverName);

        if(licenseIssued) {
            System.out.println("License Issued: Yes");
            System.out.println("License Number: " + licenseNumber);
        }
        else {
            System.out.println("License Issued: No");
        }
    }
}
    void acceptRide() {
        System.out.println(driverName + " accepted the ride");
    }
    void rejectRide() {
        System.out.println(driverName + " rejected the ride");
    }
    void displayDriverDetails() {
        System.out.println("Driver Name: " + driverName);

        if (licenseIssued) {
            System.out.println("License Issued: Yes");
            System.out.println("License Number: " + licenseNumber);
        } else {
            System.out.println("License Issued: No");
        }
    }
}