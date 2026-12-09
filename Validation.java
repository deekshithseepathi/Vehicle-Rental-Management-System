package vehicleRental;

public class Validation {
    public static boolean isValidName(String name) { return name != null && name.trim().matches("[a-zA-Z ]{2,50}"); }
    public static boolean isValidAge(int age) { return age >= 18 && age <= 70; }
    public static boolean isValidMobile(String mobile) { return mobile != null && mobile.matches("[6-9][0-9]{9}"); }
    public static boolean isValidLicense(String license) { return license != null && license.trim().length() >= 8; }
    public static boolean isValidRentalDays(int days) { return days >= 1 && days <= 30; }
    public static boolean isValidAmount(double amount) { return amount >= 0; }
}
