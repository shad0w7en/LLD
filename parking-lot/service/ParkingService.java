package service;

import model.ParkingLot;
import model.ParkingSlot;
import model.Vehicle;
import strategy.SlotAllocationStrategy;

public class ParkingService {
    private ParkingLot parkingLot;
    private SlotAllocationStrategy strategy;

    public ParkingService(ParkingLot parkingLot, SlotAllocationStrategy strategy) {
        this.parkingLot = parkingLot;
        this.strategy = strategy;
    }

    public ParkingSlot park(Vehicle vehicle) {
        return strategy.allocateSlot(parkingLot, vehicle);
    }
}