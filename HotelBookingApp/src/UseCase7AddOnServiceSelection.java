import java.util.*;

// ---------------- SERVICE CLASS ----------------
class Service {

    private String serviceName;
    private double cost;

    public Service(String serviceName, double cost) {
        this.serviceName = serviceName;
        this.cost = cost;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getCost() {
        return cost;
    }
}

// ---------------- MANAGER CLASS ----------------
class AddOnServiceManager {

    private Map<String, List<Service>> servicesByReservation;

    public AddOnServiceManager() {
        servicesByReservation = new HashMap<>();
    }

    public void addService(String reservationId, Service service) {
        servicesByReservation.putIfAbsent(reservationId, new ArrayList<>());
        servicesByReservation.get(reservationId).add(service);
    }

    public double calculateTotalServiceCost(String reservationId) {

        double total = 0.0;

        if (!servicesByReservation.containsKey(reservationId)) {
            return total;
        }

        for (Service service : servicesByReservation.get(reservationId)) {
            total += service.getCost();
        }

        return total;
    }
}

// ---------------- MAIN ----------------
public class UseCase7AddOnServiceSelection {

    public static void main(String[] args) {

        AddOnServiceManager manager = new AddOnServiceManager();

        String reservationId = "Single-1";

        // Create services
        Service spa = new Service("Spa", 1000.0);
        Service breakfast = new Service("Breakfast", 500.0);

        // Attach services
        manager.addService(reservationId, spa);
        manager.addService(reservationId, breakfast);

        // Calculate cost
        double totalCost = manager.calculateTotalServiceCost(reservationId);

        // Output
        System.out.println("Add-On Service Selection");
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Total Add-On Cost: " + totalCost);
    }
}