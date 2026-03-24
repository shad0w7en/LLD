package model;

public class Car extends Vehicle {
    public Car(String licensePlate) {
        super(licensePlate, model.enums.VehicleType.CAR);
    }
}