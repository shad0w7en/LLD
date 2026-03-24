package factory;

import model.Vehicle;
import model.enums.VehicleType;

public class VehicleFactory{
    public static Vehicle createVehicle(String number , VehicleType type){
        switch (type){
            case CAR:
                return new model.Car(number);
            case TRUCK:
                return new model.Truck(number);
            case MOTORCYCLE:
                return new model.Bike(number);
            default:
                throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}