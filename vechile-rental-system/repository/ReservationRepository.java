package repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Reservation;

public class ReservationRepository {
    private Map<String, Reservation> reservations = new HashMap<>();

    public void save(Reservation reservation) {
        reservations.put(reservation.getReservationId(), reservation);
    }

    public Reservation getReservationById(String id) {
        return reservations.get(id);
    }

    public List<Reservation> getReservationByUserId(String userId) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation reservation : reservations.values()) {
            if (reservation.getUser().getUserid().equals(userId)) {
                result.add(reservation);
            }
        }
        return result;
    }

    public List<Reservation> getReservationByVehicleId(String vehicleId) {
        List<Reservation> result = new ArrayList<>();
        for (Reservation reservation : reservations.values()) {
            if (reservation.getVehicle().getVehicleId().equals(vehicleId)) {
                result.add(reservation);
            }
        }
        return result;
    }

    public void updateReservation(Reservation reservation) {
        reservations.put(reservation.getReservationId(), reservation);
    }
}