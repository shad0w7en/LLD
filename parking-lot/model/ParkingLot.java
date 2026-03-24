package model;

import java.util.List;

public class ParkingLot {
    private List<Floor> floors;

    public ParkingLot(List<Floor> floors) {
        this.floors = floors;
    }

    public List<Floor> getFloors() {
        return floors;
    }
}