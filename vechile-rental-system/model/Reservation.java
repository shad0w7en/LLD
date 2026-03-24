package model;

import enums.*;

public class Reservation{
    private String reservationId;
    private User user;
    private Vehicle vehicle;
    private ReservationStatus reservationStatus;
    private DateInterval rentalPeriod;

    public Reservation(String reservationId, User user, Vehicle vehicle , DateInterval rentalPeriod) {
        this.reservationId = reservationId;
        this.user = user;
        this.vehicle = vehicle;
        this.rentalPeriod = rentalPeriod;
        this.reservationStatus = ReservationStatus.CREATED;
    }

    public String getReservationId() {
        return reservationId;
    }

    public User getUser() {
        return user;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ReservationStatus getReservationStatus() {
        return reservationStatus;
    }

    public void confirm() {
        this.reservationStatus = ReservationStatus.CREATED;
    }

    public void cancel() {
        this.reservationStatus = ReservationStatus.CANCELLED;
    }

    public DateInterval getRentalPeriod() {
        return rentalPeriod;
    }

    
}