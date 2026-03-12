import java.util.*;

public class AddOnServiceManager {

    private Map<String, List<AddonService>> reservationServices;

    public AddOnServiceManager() {
        reservationServices = new HashMap<>();
    }

    public void addService(String reservationId, AddonService service) {

        reservationServices
                .computeIfAbsent(reservationId, k -> new ArrayList<>())
                .add(service);

        System.out.println(service.getServiceName() + " added to reservation " + reservationId);
    }

    public void displayServices(String reservationId) {

        List<AddonService> services = reservationServices.get(reservationId);

        if (services == null || services.isEmpty()) {
            System.out.println("No add-on services selected.");
            return;
        }

        double total = 0;

        System.out.println("\nServices for reservation " + reservationId + ":");

        for (AddonService service : services) {
            System.out.println(service.getServiceName() + " - ₹" + service.getCost());
            total += service.getCost();
        }

        System.out.println("Total Add-on Cost: ₹" + total);
    }
}