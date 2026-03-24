package strategy;

import java.time.Duration;
import java.time.LocalDateTime;

import model.Ticket;

public class HourlyPricingStrategy implements PricingStrategy {

    public double calculatePrice(Ticket ticket) {
        long minutes = Duration.between(ticket.getEntryTime(), LocalDateTime.now()).toMinutes() + 1;
        long hours = (minutes + 59) / 60; 
        return hours * 10;
    }
}