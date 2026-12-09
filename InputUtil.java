package vehicleRental;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner sc = new Scanner(System.in);

    public static String readString(String message) { System.out.print(message); return sc.nextLine().trim(); }
    public static String readNonEmpty(String message) {
        while (true) {
            String value = readString(message);
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }
    public static int readInt(String message) {
        while (true) {
            try { System.out.print(message); return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid number."); }
        }
    }
    public static double readDouble(String message) {
        while (true) {
            try { System.out.print(message); return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid amount."); }
        }
    }
}
