package vehicleRental;

public class RefundManager {
    private Refund[] refunds = new Refund[200];
    private int refundCount = 0;
    private int nextRefundId = 3001;

    public Refund processRefund(Booking booking, double amount, String method) {
        if (booking == null || amount <= 0) return null;

        Refund refund = new Refund(nextRefundId++, booking.getBookingId(), amount, method);
        System.out.println("\nProcessing refund...");
        try {
            Thread.sleep(800);
            refund.setStatus("SUCCESS");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            refund.setStatus("FAILED");
        }

        if ("SUCCESS".equals(refund.getStatus())) {
            booking.recordRefund(amount);
            if (refundCount < refunds.length) refunds[refundCount++] = refund;
        }

        refund.displayRefund();
        return refund;
    }
}
