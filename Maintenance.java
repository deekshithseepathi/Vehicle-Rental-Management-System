package vehicleRental;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Maintenance {
    private int maintenanceId;
    private Vehicle vehicle;
    private String damageDescription;
    private double repairCost;
    private LocalDateTime maintenanceDate;
    private String status;

    public Maintenance(int maintenanceId, Vehicle vehicle, String damageDescription, double repairCost) {
        this.maintenanceId = maintenanceId;
        this.vehicle = vehicle;
        this.damageDescription = damageDescription;
        this.repairCost = repairCost;
        this.maintenanceDate = LocalDateTime.now();
        this.status = "PENDING";
    }

    public int getMaintenanceId() { return maintenanceId; }
    public String getStatus() { return status; }

    public void completeMaintenance() {
        status = "COMPLETED";
        vehicle.setStatus("AVAILABLE");
    }

    public void displayMaintenance() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        System.out.println("----------------------------------------");
        System.out.println("Maintenance ID : " + maintenanceId);
        System.out.println("Vehicle        : " + vehicle.getVehicleNumber());
        System.out.println("Damage         : " + damageDescription);
        System.out.printf("Repair Cost    : Rs.%.2f%n", repairCost);
        System.out.println("Date           : " + maintenanceDate.format(f));
        System.out.println("Status         : " + status);
        System.out.println("----------------------------------------");
    }
}
