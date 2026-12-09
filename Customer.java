package vehicleRental;

public class Customer {
    private int customerId;
    private String name;
    private int age;
    private String mobile;
    private String drivingLicense;

    public Customer(int customerId, String name, int age, String mobile, String drivingLicense) {
        this.customerId = customerId;
        this.name = name;
        this.age = age;
        this.mobile = mobile;
        this.drivingLicense = drivingLicense;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getMobile() { return mobile; }
    public String getDrivingLicense() { return drivingLicense; }

    public void displayCustomer() {
        System.out.println("----------------------------------------");
        System.out.println("Customer ID : " + customerId);
        System.out.println("Name        : " + name);
        System.out.println("Age         : " + age);
        System.out.println("Mobile      : " + mobile);
        System.out.println("License     : " + drivingLicense);
        System.out.println("----------------------------------------");
    }
}
