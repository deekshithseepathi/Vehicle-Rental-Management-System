package vehicleRental;

public class NotificationThread extends Thread {
    private String message;
    public NotificationThread(String message) { this.message = message; }
    @Override public void run() {
        try { Thread.sleep(500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); return; }
        System.out.println("NOTIFICATION: " + message);
    }
}
