package model;

import java.util.concurrent.locks.ReentrantLock;

import model.enums.SlotType;

public class ParkingSlot {
    private String slotId;
    private SlotType slotType;
    private boolean isOccupied = false;
    private ReentrantLock lock = new ReentrantLock();

    public ParkingSlot(String slotId, SlotType slotType) {
        this.slotId = slotId;
        this.slotType = slotType;
    }

    public boolean parkVehicle() {
        lock.lock();
        try {
            if (isOccupied) {
                return false;
            }
            isOccupied = true;
            return true;
        } finally {
            lock.unlock();
        }
    }

    public boolean unparkVehicle() {
        lock.lock();
        try {
            if (!isOccupied) {
                return false;
            }
            isOccupied = false;
            return true;
        } finally {
            lock.unlock();
        }
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public String getSlotId() {
        return slotId;
    }

    public SlotType getSlotType() {
        return slotType;
    }
}