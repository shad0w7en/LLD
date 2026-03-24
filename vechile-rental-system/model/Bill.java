package model;

public class Bill {
    private String billId;
    private double amount;
    private String reservationId;

    public Bill(String billId, double amount, String reservationId) {
        this.billId = billId;
        this.amount = amount;
        this.reservationId = reservationId;
    }

    public double getAmount() {
        return amount;
    }

    public String getBillId() {
        return billId;
    }

    public String getReservationId() {
        return reservationId;
    }
}