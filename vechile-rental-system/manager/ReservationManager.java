package manager;

import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import model.DateInterval;
import model.Reservation;
import model.User;
import model.Vehicle;
import repository.ReservationRepository;

public class ReservationManager {
    private ReservationRepository reservationRepository;
    private Lock lock = new ReentrantLock();

    public ReservationManager(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public Reservation createReservation(User user, Vehicle vehicle, DateInterval rentalPeriod) {
        lock.lock();
        try {
            Reservation reservation = new Reservation(UUID.randomUUID().toString(), user, vehicle, rentalPeriod);
            reservationRepository.save(reservation);
            reservation.confirm();
            return reservation;
        } finally {
            lock.unlock();
        }

    }

    public void cancelReservation(String reservationId) {
        lock.lock();
        try {
            Reservation reservation = reservationRepository.getReservationById(reservationId);
            if (reservation != null) {
                reservation.cancel();
                reservationRepository.updateReservation(reservation);
            }
        } finally {
            lock.unlock();
        }
    }
}