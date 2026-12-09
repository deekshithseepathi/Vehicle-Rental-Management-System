package vehicleRental;

public class Refund {
    private int refundId;
    private int bookingId;
    private double amount;
    private String method;
    private String status;

    public Refund(int refundId, int bookingId, double amount, String method) {
        this.refundId = refundId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.method = method;
        this.status = "PENDING";
    }

    public void setStatus(String status) { this.status = status; }
    public int getRefundId() { return refundId; }
    public int getBookingId() { return bookingId; }
    public double getAmount() { return amount; }
    public String getMethod() { return method; }
    public String getStatus() { return status; }

    public void displayRefund() {
        System.out.println("\n----------- REFUND -----------");
        System.out.println("Refund ID  : " + refundId);
        System.out.println("Booking ID : " + bookingId);
        System.out.printf("Amount     : Rs.%.2f%n", amount);
        System.out.println("Method     : " + method);
        System.out.println("Status     : " + status);
        System.out.println("------------------------------");
    }
}
