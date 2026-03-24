package strategy;

import model.Reservation;

public class DailyBillingStrategy implements BillingStrategy {

    @Override
    public double calculateBill(Reservation reservation, double basePrice) {
        double rentalDays = reservation.getRentalPeriod().getDays() * basePrice;
        return rentalDays;
    }

}