package vehicleRental;

public class Car extends Vehicle {
    private int seats;

    public Car(int vehicleId, String vehicleNumber, String brand, String model, double rentPerDay, int seats) {
        super(vehicleId, vehicleNumber, brand, model, rentPerDay);
        this.seats = seats;
    }

    public int getSeats() { return seats; }

    @Override
    public String getVehicleType() { return "Car (" + seats + " Seats)"; }
}
