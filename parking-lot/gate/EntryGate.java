package gate;

import java.util.UUID;

import model.ParkingSlot;
import model.Ticket;
import model.Vehicle;
import service.ParkingService;

public class EntryGate {
    private ParkingService parkingService;

    public EntryGate(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    public Ticket issueTicket(Vehicle vehicle) {
        ParkingSlot slot = parkingService.park(vehicle);
        return new Ticket(UUID.randomUUID().toString(), vehicle, slot);
    }
}