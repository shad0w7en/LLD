package strategy;

public class UpiPaymentStrategy implements PaymentStrategy {

    @Override
    public boolean processPayment(double amount) {

        System.out.println("Processing UPI payment of amount: " + amount);

        return true;
    }
}