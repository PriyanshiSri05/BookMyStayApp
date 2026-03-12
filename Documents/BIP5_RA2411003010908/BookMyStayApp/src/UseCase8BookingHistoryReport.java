public class UseCase8BookingHistoryReport {

    public static void main(String[] args) {

        BookingHistory history = new BookingHistory();

        history.addReservation(new Reservation("Priyanshi", "Single"));
        history.addReservation(new Reservation("Amit", "Double"));
        history.addReservation(new Reservation("Neha", "Suite"));
        history.addReservation(new Reservation("Rahul", "Single"));

        BookingReportService reportService = new BookingReportService();

        reportService.generateReport(history);
    }
}