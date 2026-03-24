package strategy;

import model.Reservation;

public interface BillingStrategy {
    double calculateBill(Reservation reservation , double basePrice);
}