package manager;

import model.Bill;
import model.Reservation;
import strategy.BillingStrategy;

public class BillManager {
    private BillingStrategy billingStrategy;

    public BillManager(BillingStrategy billingStrategy) {
        this.billingStrategy = billingStrategy;
    }

    public Bill generateBill(Reservation reservation, double basePrice) {
        double amount = billingStrategy.calculateBill(reservation, basePrice);
        String billId = "BILL-" + reservation.getReservationId();
        return new Bill(billId, amount, reservation.getReservationId());
    }
}