import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Customer details
        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        System.out.print("Enter Customer Phone Number: ");
        String phoneNumber = sc.nextLine();

        Customer customer = new Customer(customerName, phoneNumber);

        System.out.println("\nWelcome " + customer.customerName);

        customer.bookRide();


        // Vehicle selection
        System.out.println("\nChoose Vehicle:");
        System.out.println("1. Bike");
        System.out.println("2. Auto");
        System.out.println("3. Cab");
        System.out.println("4. Electric Cab");

        int vehicleChoice = sc.nextInt();


        Vehicle vehicle;


        switch (vehicleChoice) {


            case 1:
                Driver bikeDriver = new Driver(
                        "Rahul",
                        "DL12345",
                        true
                );

                vehicle = new Bike(
                        "KA01AB1234",
                        "Electric",
                        bikeDriver
                );

                break;


            case 2:
                Driver autoDriver = new Driver(
                        "Arun",
                        "DL67890",
                        true
                );

                vehicle = new Auto(
                        "KA02CD5678",
                        "Diesel",
                        autoDriver
                );

                break;


            case 3:

                System.out.println("\nSelect Car Type:");
                System.out.println("1. SUV");
                System.out.println("2. Sedan");

                int carChoice = sc.nextInt();

                String carType;

                if (carChoice == 1) {
                    carType = "SUV";
                } else {
                    carType = "Sedan";
                }


                System.out.println("\nSelect AC Option:");
                System.out.println("1. With AC");
                System.out.println("2. Without AC");

                int acChoice = sc.nextInt();

                String acType;

                if (acChoice == 1) {
                    acType = "With AC";
                } else {
                    acType = "Without AC";
                }


                Driver cabDriver = new Driver(
                        "Kiran",
                        "DL98765",
                        true
                );


                vehicle = new Cab(
                        "KA03EF9876",
                        "Diesel",
                        cabDriver,
                        carType,
                        acType
                );

                break;



            case 4:

                System.out.println("\nSelect Electric Car Type:");
                System.out.println("1. SUV");
                System.out.println("2. Sedan");

                int electricCarChoice = sc.nextInt();

                String electricCarType;

                if (electricCarChoice == 1) {
                    electricCarType = "SUV";
                } else {
                    electricCarType = "Sedan";
                }


                System.out.println("\nSelect AC Option:");
                System.out.println("1. With AC");
                System.out.println("2. Without AC");

                int electricACChoice = sc.nextInt();

                String electricACType;

                if (electricACChoice == 1) {
                    electricACType = "With AC";
                } else {
                    electricACType = "Without AC";
                }


                Driver electricDriver = new Driver(
                        "Vijay",
                        "DL55555",
                        true
                );


                vehicle = new ElectricCab(
                        "KA04GH4567",
                        "Electric",
                        electricDriver,
                        electricCarType,
                        electricACType
                );

                break;



            default:
                System.out.println("Invalid vehicle selection");
                sc.close();
                return;
        }



        // Display vehicle and driver details
        vehicle.displayDetails();



        // Distance and fare
        System.out.print("\nEnter distance (km): ");
        double distance = sc.nextDouble();


        double fare = vehicle.calculateFare(distance);

        System.out.println("Ride Fare: ₹" + fare);



        // OTP validation
        boolean otpVerified = customer.validateOTP();



        if (otpVerified) {
            vehicle.startRide();
            System.out.println("Ride is in progress...");
            System.out.println("Ride finished");
            vehicle.endRide();
            System.out.println("Ride ended");
            // Electric vehicle charging
            if (vehicle instanceof Chargeable) {
                System.out.println("\nElectric vehicle detected");
                ((Chargeable) vehicle).chargeBattery();
            }



            // Payment after ride completion
            System.out.println("\nSelect Payment Method:");

            System.out.println("1. UPI");
            System.out.println("2. Wallet");
            System.out.println("3. Card");


            int paymentChoice = sc.nextInt();


            PaymentGateway payment;



            switch(paymentChoice) {

                case 1:
                    payment = new UPI();
                    break;


                case 2:
                    payment = new Wallet();
                    break;


                case 3:
                    payment = new Card();
                    break;


                default:
                    System.out.println("Invalid Payment Method");
                    sc.close();
                    return;
            }



            customer.payRide(payment, fare);



        } else {

            System.out.println("OTP verification failed. Ride cancelled.");

        }


        sc.close();

    }
}