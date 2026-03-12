 public class UseCase5BookingRequestQueue {

    public static void main(String[] args) {

        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        Reservation r1 = new Reservation("Priyanshi", "Single");
        Reservation r2 = new Reservation("Amit", "Double");
        Reservation r3 = new Reservation("Neha", "Suite");

        bookingQueue.addBookingRequest(r1);
        bookingQueue.addBookingRequest(r2);
        bookingQueue.addBookingRequest(r3);

        bookingQueue.displayQueue();

        System.out.println("\nProcessing requests (FIFO):");

        while (!bookingQueue.isEmpty()) {

            Reservation processed = bookingQueue.processNextRequest();

            System.out.println(
                    "Processing booking for "
                            + processed.getGuestName()
                            + " -> "
                            + processed.getRoomType()
            );
        }
    }
}

