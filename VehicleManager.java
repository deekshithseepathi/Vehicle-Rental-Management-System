package vehicleRental;

public class VehicleManager {
    private Vehicle[] vehicles = new Vehicle[50];
    private int count = 0;

    public VehicleManager() {
        addVehicle(new Car(101, "TS09AB1234", "Toyota", "Innova", 2500, 7));
        addVehicle(new Car(102, "TS10CD5678", "Hyundai", "Creta", 2200, 5));
        addVehicle(new Bike(103, "TS11EF9012", "Royal Enfield", "Classic 350", 1000, 350));
        addVehicle(new Bike(104, "TS12GH3456", "Honda", "Activa", 600, 110));
    }

    private void addVehicle(Vehicle vehicle) { vehicles[count++] = vehicle; }

    public void displayAvailableVehicles() {
        boolean found = false;
        System.out.println("\n" + ConsoleColor.color(ConsoleColor.GREEN + ConsoleColor.BOLD,
                "========== AVAILABLE VEHICLES =========="));
        for (int i = 0; i < count; i++) {
            if ("AVAILABLE".equals(vehicles[i].getStatus())) { vehicles[i].displayVehicle(); found = true; }
        }
        if (!found) System.out.println(ConsoleColor.color(ConsoleColor.RED, "No vehicles are currently available."));
    }

    public Vehicle findVehicle(int vehicleId) {
        for (int i = 0; i < count; i++) if (vehicles[i].getVehicleId() == vehicleId) return vehicles[i];
        return null;
    }
}
