package model;

import enums.PaymentStatus;

public class Payment {
    private String paymentId;
    private String reservationId;
    private PaymentStatus paymentStatus;

    public Payment(String paymentId, String reservationId) {
        this.paymentId = paymentId;
        this.reservationId = reservationId;
        this.paymentStatus = PaymentStatus.PENDING;
    }

    public void success() {
        this.paymentStatus = PaymentStatus.COMPLETED;
    }

    public void fail() {
        this.paymentStatus = PaymentStatus.FAILED;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public String getReservationId() {
        return reservationId;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }
}