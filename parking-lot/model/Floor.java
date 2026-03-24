package model;

import java.util.List;
import java.util.Optional;

import model.enums.SlotType;
import model.enums.VehicleType;

public class Floor {
    private int floorNumber;
    private List<ParkingSlot> parkingSlots;

    public Floor(int floorNumber, List<ParkingSlot> parkingSlots) {
        this.floorNumber = floorNumber;
        this.parkingSlots = parkingSlots;
    }

    public Optional<ParkingSlot> findAvailableSlot(Vehicle vehicle) {
        for (ParkingSlot slot : parkingSlots) {
            if (!slot.isOccupied() && isCompatible(slot.getSlotType(), vehicle.getType())) {
                return Optional.of(slot);
            }
        }
        return Optional.empty();
    }

    private boolean isCompatible(SlotType slotType, VehicleType vehicleType) {
        switch (vehicleType) {
            case MOTORCYCLE:
                return slotType == SlotType.SMALL || slotType == SlotType.MEDIUM || slotType == SlotType.LARGE;
            case CAR:
                return slotType == SlotType.MEDIUM || slotType == SlotType.LARGE;
            case TRUCK:
                return slotType == SlotType.LARGE;
            default:
                return false;
        }
    }
}