package gate;

import model.Ticket;
import strategy.PricingStrategy;

public class ExitGate {
    private PricingStrategy pricingStrategy;

    public ExitGate(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public double checkout(Ticket ticket) {
        double amount = pricingStrategy.calculatePrice(ticket);

        ticket.getParkingSlot().unparkVehicle();
        ticket.markAsPaid();

        return amount;
    }
}