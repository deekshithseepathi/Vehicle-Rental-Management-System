package vehicleRental;

public class PaymentThread extends Thread {
    private Payment payment;
    public PaymentThread(Payment payment) { this.payment = payment; }
    @Override public void run() {
        System.out.println("\nProcessing " + payment.getMethod() + " payment...");
        try { Thread.sleep(1500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); payment.setStatus("FAILED"); return; }
        payment.setStatus("SUCCESS");
        System.out.println("Payment completed successfully.");
    }
}
