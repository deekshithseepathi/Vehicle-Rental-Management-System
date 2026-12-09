package vehicleRental;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
    private int bookingId;
    private Customer customer;
    private Vehicle vehicle;
    private int rentalDays;
    private LocalDateTime bookingDate;
    private LocalDateTime expectedReturnDate;
    private LocalDateTime actualReturnDate;
    private double rentalAmount;
    private double lateCharge;
    private double damageCharge;
    private double cancellationCharge;
    private String status;
    private String damageDescription;
    private double amountPaid;
    private double amountRefunded;
    private String paymentMethod;

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public Booking(int bookingId, Customer customer, Vehicle vehicle, int rentalDays) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.vehicle = vehicle;
        this.rentalDays = rentalDays;
        this.bookingDate = LocalDateTime.now();
        this.expectedReturnDate = bookingDate.plusDays(rentalDays);
        this.rentalAmount = vehicle.getRentPerDay() * rentalDays;
        this.status = "ACTIVE";
        this.damageDescription = "None";
        this.amountPaid = 0.0;
        this.amountRefunded = 0.0;
        this.paymentMethod = "Not Paid";
    }

    public int getBookingId() { return bookingId; }
    public Customer getCustomer() { return customer; }
    public Vehicle getVehicle() { return vehicle; }
    public int getRentalDays() { return rentalDays; }
    public LocalDateTime getExpectedReturnDate() { return expectedReturnDate; }
    public double getRentalAmount() { return rentalAmount; }
    public double getLateCharge() { return lateCharge; }
    public double getDamageCharge() { return damageCharge; }
    public double getCancellationCharge() { return cancellationCharge; }
    public String getStatus() { return status; }
    public String getDamageDescription() { return damageDescription; }
    public double getAmountPaid() { return amountPaid; }
    public double getAmountRefunded() { return amountRefunded; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getRefundAmount() {
        if (!"CANCELLED".equals(status)) return 0.0;
        return Math.max(0.0, amountPaid - cancellationCharge - amountRefunded);
    }
    public double getBalanceDue() {
        if ("CANCELLED".equals(status)) {
            return Math.max(0.0, cancellationCharge - amountPaid);
        }
        return Math.max(0.0, getTotalAmount() - amountPaid);
    }

    public void recordRefund(double amount) {
        if (amount > 0) amountRefunded += amount;
    }

    public void recordPayment(double amount, String method) {
        if (amount > 0) {
            amountPaid += amount;
            paymentMethod = method;
        }
    }

    public void calculateLateCharge() {
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(expectedReturnDate) && !"RETURNED".equals(status) && !"CANCELLED".equals(status)) {
            long hours = Duration.between(expectedReturnDate, now).toHours();
            long daysLate = (hours / 24) + 1;
            lateCharge = daysLate * 500.0;
        } else {
            lateCharge = 0;
        }
    }

    public void addDamage(String description, double cost) {
        damageDescription = description;
        damageCharge = cost;
    }

    public void addCancellationCharge(double amount) { cancellationCharge = amount; }
    public void markOverdue() { if ("ACTIVE".equals(status)) status = "OVERDUE"; }
    public void markReturned() { actualReturnDate = LocalDateTime.now(); status = "RETURNED"; }
    public void markCancelled() { status = "CANCELLED"; }
    public double getTotalAmount() { return rentalAmount + lateCharge + damageCharge + cancellationCharge; }

    public void displayBooking() {
        System.out.println("\n========================================");
        System.out.println("             BOOKING DETAILS");
        System.out.println("========================================");
        System.out.println("Booking ID       : " + bookingId);
        System.out.println("Customer ID      : " + customer.getCustomerId());
        System.out.println("Customer         : " + customer.getName());
        System.out.println("Vehicle          : " + vehicle.getVehicleNumber());
        System.out.println("Booking Date     : " + bookingDate.format(FORMAT));
        System.out.println("Expected Return  : " + expectedReturnDate.format(FORMAT));
        if (actualReturnDate != null) System.out.println("Actual Return    : " + actualReturnDate.format(FORMAT));
        System.out.println("Rental Days      : " + rentalDays);
        System.out.printf("Rental Amount    : Rs.%.2f%n", rentalAmount);
        System.out.printf("Late Charge      : Rs.%.2f%n", lateCharge);
        System.out.printf("Damage Charge    : Rs.%.2f%n", damageCharge);
        System.out.printf("Cancellation     : Rs.%.2f%n", cancellationCharge);
        System.out.printf("Total Amount     : Rs.%.2f%n", getTotalAmount());
        System.out.printf("Amount Paid      : Rs.%.2f%n", amountPaid);
        System.out.printf("Balance Due      : Rs.%.2f%n", getBalanceDue());
        System.out.println("Payment Method   : " + paymentMethod);
        System.out.println("Status           : " + status);
        System.out.println("Damage Details   : " + damageDescription);
        System.out.println("========================================");
    }
}
