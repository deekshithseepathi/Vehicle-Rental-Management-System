package vehicleRental;

public class Payment {
    private int paymentId;
    private int bookingId;
    private double amount;
    private String method;
    private String status;

    public Payment(int paymentId, int bookingId, double amount, String method) {
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.method = method;
        this.status = "PENDING";
    }

    public void setStatus(String status) { this.status = status; }
    public int getPaymentId() { return paymentId; }
    public int getBookingId() { return bookingId; }
    public double getAmount() { return amount; }
    public String getMethod() { return method; }
    public String getStatus() { return status; }

    public void displayPayment() {
        System.out.println("\n----------- PAYMENT -----------");
        System.out.println("Payment ID : " + paymentId);
        System.out.println("Booking ID : " + bookingId);
        System.out.printf("Amount     : Rs.%.2f%n", amount);
        System.out.println("Method     : " + method);
        System.out.println("Status     : " + status);
        System.out.println("-------------------------------");
    }
}
