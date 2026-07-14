import java.util.Scanner;


class Customer {


    String customerName;
    String phoneNumber;



    Customer(String customerName,String phoneNumber) {

        this.customerName = customerName;
        this.phoneNumber = phoneNumber;

    }
    void bookRide() {
        System.out.println(customerName + " booked a ride");
    }
    boolean validateOTP() {
        Scanner sc = new Scanner(System.in);
        int otp = 1234;
        System.out.println("\nOTP sent: " + otp);
        System.out.print("Enter OTP: ");
        int enteredOTP = sc.nextInt();
        if(otp == enteredOTP) {
            System.out.println("OTP Verified");
            return true;
        }
        return false;
    }
    void payRide(PaymentGateway payment,double amount) {
        payment.pay(amount);
    }
}