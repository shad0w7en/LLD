
import java.time.LocalDate;
import java.util.List;

import manager.BillManager;
import manager.PaymentManager;
import manager.ReservationManager;
import manager.VehicleInventoryManager;
import model.DateInterval;
import model.User;
import model.Vehicle;
import repository.ReservationRepository;
import service.RentalService;
import strategy.DailyBillingStrategy;
import strategy.UpiPaymentStrategy;

public class Main {
    public static void main(String[] args) {
        ReservationRepository repo = new ReservationRepository();

        VehicleInventoryManager inventory = new VehicleInventoryManager(repo);
        Vehicle vehicle1 = new Vehicle("V1", "CAR", 1000);
        User user1 = new User("U1", "John Doe", "josdfsdfsle.com");
        inventory.addVehicle(vehicle1);

        ReservationManager reservationManager = new ReservationManager(repo);

        BillManager billManager = new BillManager(new DailyBillingStrategy());
        PaymentManager paymentManager = new PaymentManager(new UpiPaymentStrategy());

        RentalService service = new RentalService(inventory, reservationManager, billManager, paymentManager);

        DateInterval interval = new DateInterval(LocalDate.now(), LocalDate.now().plusDays(3));

        System.out.println("Available vehicles: " + service.searchAvailableVehicles(interval).size());
        // Get available vehicles
        List<Vehicle> available = service.searchAvailableVehicles(interval);

        System.out.println("Available vehicles:");
        if (available.isEmpty()) {
            System.out.println("No vehicles available for the selected interval.");
        } else {
            for (Vehicle v : available) {
                System.out.println("Vehicle ID: " + v.getVehicleId() + ", Type: " + v.getType() + ", Price: "
                        + v.getRentalPricePerDay());
            }
        }

        service.book(vehicle1, user1, interval);
    }
}