package vehicleRental;

public class Bike extends Vehicle {
    private int engineCC;

    public Bike(int vehicleId, String vehicleNumber, String brand, String model, double rentPerDay, int engineCC) {
        super(vehicleId, vehicleNumber, brand, model, rentPerDay);
        this.engineCC = engineCC;
    }

    public int getEngineCC() { return engineCC; }

    @Override
    public String getVehicleType() { return "Bike (" + engineCC + " CC)"; }
}
