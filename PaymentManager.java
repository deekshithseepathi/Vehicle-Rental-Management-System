package vehicleRental;

public class PaymentManager {
    private Payment[] payments = new Payment[200];
    private int paymentCount = 0;
    private int nextPaymentId = 2001;

    public Payment processPayment(Booking booking, String method, double amount, String purpose) {
        if (booking == null || amount <= 0) return null;

        Payment payment = new Payment(nextPaymentId++, booking.getBookingId(), amount, method);
        PaymentThread thread = new PaymentThread(payment);
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            payment.setStatus("FAILED");
        }

        if ("SUCCESS".equals(payment.getStatus())) {
            booking.recordPayment(amount, method);
            if (paymentCount < payments.length) {
                payments[paymentCount++] = payment;
            }
        }

        System.out.println("\nPayment Purpose : " + purpose);
        payment.displayPayment();
        return payment;
    }

    public Payment processPayment(Booking booking, String method) {
        if (booking == null) return null;
        return processPayment(booking, method, booking.getBalanceDue(), "Rental Payment");
    }
}
