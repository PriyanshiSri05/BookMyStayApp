public class UseCase6RoomAllocation {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        BookingRequestQueue queue = new BookingRequestQueue();

        queue.addBookingRequest(new Reservation("Priyanshi", "Single"));
        queue.addBookingRequest(new Reservation("Amit", "Double"));
        queue.addBookingRequest(new Reservation("Neha", "Suite"));
        queue.addBookingRequest(new Reservation("Rahul", "Single"));

        RoomAllocationService allocationService = new RoomAllocationService();

        while (!queue.isEmpty()) {

            Reservation request = queue.processNextRequest();

            allocationService.allocateRoom(request, inventory);
        }

        System.out.println("Remaining Inventory:");
        System.out.println(inventory.getRoomAvailability());
    }
}