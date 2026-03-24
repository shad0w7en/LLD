package manager;

import java.util.ArrayList;
import java.util.List;

import enums.VechileStatus;
import model.DateInterval;
import model.Vehicle;
import repository.ReservationRepository;

public class VehicleInventoryManager {
    private List<Vehicle> vehicles = new ArrayList<>();

    private ReservationRepository repo;

    public VehicleInventoryManager( ReservationRepository repo) {
        this.repo = repo;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public List<Vehicle> searchAvailableVehicles(DateInterval rentalPeriod) {
        List<Vehicle> availableVehicles = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getStatus() == VechileStatus.AVAILABLE) {
                boolean isAvailable = true;
                for (model.Reservation reservation : repo.getReservationByVehicleId(vehicle.getVehicleId())) {
                    if (reservation.getRentalPeriod().overlaps(rentalPeriod)) {
                        isAvailable = false;
                        break;
                    }
                }
                if (isAvailable) {
                    availableVehicles.add(vehicle);
                }
            }
        }
        return availableVehicles;
    }
}