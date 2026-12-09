package vehicleRental;

public abstract class Vehicle {
    protected int vehicleId;
    protected String vehicleNumber;
    protected String brand;
    protected String model;
    protected double rentPerDay;
    protected String status;

    public Vehicle(int vehicleId, String vehicleNumber, String brand, String model, double rentPerDay) {
        this.vehicleId = vehicleId;
        this.vehicleNumber = vehicleNumber;
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.status = "AVAILABLE";
    }

    public int getVehicleId() { return vehicleId; }
    public String getVehicleNumber() { return vehicleNumber; }
    public double getRentPerDay() { return rentPerDay; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public abstract String getVehicleType();

    public void displayVehicle() {
        System.out.println(ConsoleColor.color(ConsoleColor.GREEN, "----------------------------------------"));
        System.out.println(ConsoleColor.color(ConsoleColor.WHITE + ConsoleColor.BOLD,
                "Vehicle ID     : " + vehicleId));
        System.out.println("Type           : " + ConsoleColor.color(ConsoleColor.CYAN, getVehicleType()));
        System.out.println("Vehicle Number : " + ConsoleColor.color(ConsoleColor.CYAN, vehicleNumber));
        System.out.println("Brand          : " + brand);
        System.out.println("Model          : " + model);
        System.out.printf("Rent Per Day   : %s%n",
                ConsoleColor.color(ConsoleColor.YELLOW, String.format("Rs.%.2f", rentPerDay)));
        System.out.println("Status         : " + ConsoleColor.color(ConsoleColor.GREEN + ConsoleColor.BOLD, status));
        System.out.println(ConsoleColor.color(ConsoleColor.GREEN, "----------------------------------------"));
    }
}
