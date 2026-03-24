package model;

import enums.VechileStatus;

public class Vehicle {
    private String vehicleId;
    private String type;
    private VechileStatus status = VechileStatus.AVAILABLE;
    private double rentalPricePerDay;

    public Vehicle(String vehicleId, String type, double rentalPricePerDay) {
        this.vehicleId = vehicleId;
        this.type = type;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getType() {
        return type;
    }

    public VechileStatus getStatus() {
        return status;
    }

    public double getRentalPricePerDay() {
        return rentalPricePerDay;
    }

    public void setStatus(VechileStatus status) {
        this.status = status;
    }

}