package model;

public class Bike extends Vehicle {
    public Bike(String licensePlate) {
        super(licensePlate, model.enums.VehicleType.MOTORCYCLE);
    }
}