interface PaymentGateway {
    void pay(double amount);
}

class UPI implements PaymentGateway {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI");
    }
}

class Wallet implements PaymentGateway {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Wallet");
    }
}

class Card implements PaymentGateway {
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using Card");
    }
}