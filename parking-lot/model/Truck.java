package model;

public class Truck extends Vehicle {
    public Truck(String licensePlate) {
        super(licensePlate, model.enums.VehicleType.TRUCK);
    }
}