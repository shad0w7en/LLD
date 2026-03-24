package strategy;

import model.Floor;
import model.ParkingLot;
import model.ParkingSlot;
import model.Vehicle;

public class NearestSlotStrategy implements SlotAllocationStrategy {

    public ParkingSlot allocateSlot(ParkingLot lot, Vehicle vehicle) {

        for (Floor floor : lot.getFloors()) {

            var slotOpt = floor.findAvailableSlot(vehicle);

            if (slotOpt.isPresent()) {
                ParkingSlot slot = slotOpt.get();

                if (slot.parkVehicle()) {
                    return slot;
                }
            }
        }

        throw new RuntimeException("Parking Full");
    }

}