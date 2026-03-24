
import java.util.*;

import factory.VehicleFactory;
import gate.EntryGate;
import gate.ExitGate;
import model.Floor;
import model.ParkingLot;
import model.ParkingSlot;
import model.Ticket;
import model.Vehicle;
import model.enums.SlotType;
import model.enums.VehicleType;
import service.ParkingService;
import strategy.HourlyPricingStrategy;
import strategy.NearestSlotStrategy;

public class Main {
    public static void main(String[] args) {

        List<ParkingSlot> slots = List.of(
                new ParkingSlot("a", SlotType.SMALL),
                new ParkingSlot("b", SlotType.MEDIUM),
                new ParkingSlot("c", SlotType.LARGE));

        Floor floor = new Floor(1, slots);
        ParkingLot lot = new ParkingLot(List.of(floor));

        ParkingService parkingService = new ParkingService(lot, new NearestSlotStrategy());

        EntryGate entryGate = new EntryGate(parkingService);
        ExitGate exitGate = new ExitGate(new HourlyPricingStrategy());

        Vehicle car = VehicleFactory.createVehicle("KA01", VehicleType.CAR);

        Ticket ticket = entryGate.issueTicket(car);

        System.out.println("Parked!");

        double amount = exitGate.checkout(ticket);

        System.out.println("Paid: " + amount);
    }
}