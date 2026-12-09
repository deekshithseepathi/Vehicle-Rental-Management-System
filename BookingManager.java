package vehicleRental;

import java.time.LocalDateTime;

public class BookingManager {
    private Booking[] bookings = new Booking[100];
    private Maintenance[] maintenanceRecords = new Maintenance[100];
    private int bookingCount = 0, maintenanceCount = 0;
    private int nextBookingId = 1001, nextMaintenanceId = 501;

    public Booking createBooking(Customer customer, Vehicle vehicle, int rentalDays) {
        if (vehicle == null || !"AVAILABLE".equals(vehicle.getStatus())) { System.out.println("Vehicle is not available."); return null; }
        Booking booking = new Booking(nextBookingId++, customer, vehicle, rentalDays);
        bookings[bookingCount++] = booking;
        vehicle.setStatus("RENTED");
        System.out.println("\nBooking created successfully.");
        booking.displayBooking();
        return booking;
    }

    public Booking findBooking(int bookingId) {
        for (int i = 0; i < bookingCount; i++) if (bookings[i].getBookingId() == bookingId) return bookings[i];
        return null;
    }

    public void checkOverdueBookings() {
        for (int i = 0; i < bookingCount; i++) {
            Booking b = bookings[i];
            if (("ACTIVE".equals(b.getStatus()) || "OVERDUE".equals(b.getStatus())) && LocalDateTime.now().isAfter(b.getExpectedReturnDate())) {
                b.markOverdue();
                b.calculateLateCharge();
            }
        }
    }

    public void returnVehicle(int bookingId, boolean damaged, String description, double damageCost) {
        Booking booking = findBooking(bookingId);
        if (booking == null) { System.out.println("Booking not found."); return; }
        if ("RETURNED".equals(booking.getStatus())) { System.out.println("Vehicle has already been returned."); return; }
        if ("CANCELLED".equals(booking.getStatus())) { System.out.println("Cancelled booking cannot be returned."); return; }

        booking.calculateLateCharge();
        if (damaged) {
            booking.addDamage(description, damageCost);
            Maintenance m = new Maintenance(nextMaintenanceId++, booking.getVehicle(), description, damageCost);
            maintenanceRecords[maintenanceCount++] = m;
            booking.getVehicle().setStatus("UNDER_MAINTENANCE");
            System.out.println("\nVehicle returned with damage. Maintenance record created.");
        } else {
            booking.getVehicle().setStatus("AVAILABLE");
            System.out.println("\nVehicle returned without damage. Vehicle is AVAILABLE.");
        }
        booking.markReturned();
        booking.displayBooking();
    }

    public Booking cancelBooking(int bookingId) {
        Booking booking = findBooking(bookingId);
        if (booking == null) {
            System.out.println("Booking not found.");
            return null;
        }
        if ("RETURNED".equals(booking.getStatus()) || "CANCELLED".equals(booking.getStatus())) {
            System.out.println("This booking cannot be cancelled.");
            return null;
        }

        booking.addCancellationCharge(500.0);
        booking.markCancelled();
        booking.getVehicle().setStatus("AVAILABLE");

        System.out.println("\nBooking cancelled successfully.");
        System.out.printf("Cancellation fee : Rs.%.2f%n", booking.getCancellationCharge());

        if (booking.getAmountPaid() > 0) {
            double refund = booking.getRefundAmount();
            if (refund > 0) {
                System.out.printf("Amount paid      : Rs.%.2f%n", booking.getAmountPaid());
                System.out.printf("Refund amount    : Rs.%.2f%n", refund);
                System.out.println("Cancellation fee will be deducted from the refund.");
            } else {
                System.out.printf("Amount paid      : Rs.%.2f%n", booking.getAmountPaid());
                System.out.println("No refund is due because the cancellation fee exceeds the amount paid.");
            }
        } else {
            System.out.printf("Cancellation amount due : Rs.%.2f%n", booking.getBalanceDue());
        }
        return booking;
    }

    public void displayCustomerHistory(int customerId) {
        boolean found = false;
        for (int i = 0; i < bookingCount; i++) if (bookings[i].getCustomer().getCustomerId() == customerId) { bookings[i].displayBooking(); found = true; }
        if (!found) System.out.println("No rental history found for this customer.");
    }

    public void displayMaintenanceVehicles() {
        boolean found = false;
        for (int i = 0; i < maintenanceCount; i++) if ("PENDING".equals(maintenanceRecords[i].getStatus())) { maintenanceRecords[i].displayMaintenance(); found = true; }
        if (!found) System.out.println("No pending maintenance records.");
    }

    public void completeMaintenance(int maintenanceId) {
        for (int i = 0; i < maintenanceCount; i++) if (maintenanceRecords[i].getMaintenanceId() == maintenanceId) {
            maintenanceRecords[i].completeMaintenance();
            System.out.println("Maintenance completed. Vehicle is now AVAILABLE.");
            return;
        }
        System.out.println("Maintenance ID not found.");
    }
}
