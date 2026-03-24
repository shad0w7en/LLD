package service;

import java.util.List;

import manager.BillManager;
import manager.PaymentManager;
import manager.ReservationManager;
import manager.VehicleInventoryManager;
import model.Bill;
import model.DateInterval;
import model.Reservation;
import model.User;
import model.Vehicle;

public class RentalService {
    private VehicleInventoryManager inventoryManager;
    private ReservationManager reservationManager;
    private BillManager billManager;
    private PaymentManager paymentManager;

    public RentalService(VehicleInventoryManager inventoryManager, ReservationManager reservationManager, BillManager billManager, PaymentManager paymentManager) {
        this.inventoryManager = inventoryManager;
        this.reservationManager = reservationManager;
        this.billManager = billManager;
        this.paymentManager = paymentManager;
    }

    public List<Vehicle> searchAvailableVehicles(DateInterval rentalPeriod) {
        return inventoryManager.searchAvailableVehicles(rentalPeriod);
    }

    public void book(Vehicle vehicleId , User userId, DateInterval rentalPeriod) {
       Reservation reservation = reservationManager.createReservation(userId, vehicleId, rentalPeriod);
       Bill bill = billManager.generateBill(reservation , vehicleId.getRentalPricePerDay());
       boolean paymentSuccess = paymentManager.processPayment(bill.getAmount());
    }
}