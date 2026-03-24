package manager;

import strategy.PaymentStrategy;

public class PaymentManager {
   private PaymentStrategy paymentStrategy;

    public PaymentManager(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public boolean processPayment(double amount) {
        return paymentStrategy.processPayment(amount);
    }
}