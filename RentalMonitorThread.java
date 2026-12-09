package vehicleRental;

public class RentalMonitorThread extends Thread {
    private BookingManager bookingManager;
    private volatile boolean running = true;
    public RentalMonitorThread(BookingManager bookingManager) { this.bookingManager = bookingManager; setDaemon(true); }
    @Override public void run() {
        while (running) {
            bookingManager.checkOverdueBookings();
            try { Thread.sleep(10000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); break; }
        }
    }
    public void stopMonitor() { running = false; interrupt(); }
}
