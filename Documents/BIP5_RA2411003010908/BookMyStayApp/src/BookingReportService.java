import java.util.List;

public class BookingReportService {

    public void generateReport(BookingHistory history) {

        List<Reservation> reservations = history.getConfirmedReservations();

        if (reservations.isEmpty()) {
            System.out.println("No confirmed bookings.");
            return;
        }

        System.out.println("\nBooking History Report");
        System.out.println("----------------------");

        for (Reservation r : reservations) {
            System.out.println("Guest: " + r.getGuestName()
                    + " | Room Type: " + r.getRoomType());
        }

        System.out.println("\nTotal Bookings: " + reservations.size());
    }
}