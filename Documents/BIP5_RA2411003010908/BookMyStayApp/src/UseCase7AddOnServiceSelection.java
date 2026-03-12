public class UseCase7AddOnServiceSelection {

    public static void main(String[] args) {

        AddOnServiceManager manager = new AddOnServiceManager();

        String reservationId = "SI-1";

        AddonService breakfast = new AddonService("Breakfast", 500);
        AddonService spa = new AddonService("Spa", 2000);
        AddonService pickup = new AddonService("Airport Pickup", 800);

        manager.addService(reservationId, breakfast);
        manager.addService(reservationId, spa);
        manager.addService(reservationId, pickup);

        manager.displayServices(reservationId);
    }
}