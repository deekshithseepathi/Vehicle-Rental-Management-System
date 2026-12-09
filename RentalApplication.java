package vehicleRental;

public class RentalApplication {
    private static VehicleManager vehicleManager = new VehicleManager();
    private static BookingManager bookingManager = new BookingManager();
    private static PaymentManager paymentManager = new PaymentManager();
    private static RefundManager refundManager = new RefundManager();
    private static int nextCustomerId = 1;

    public static void main(String[] args) {
        RentalMonitorThread monitor = new RentalMonitorThread(bookingManager);
        monitor.start();
        int choice;
        System.out.println(ConsoleColor.color(ConsoleColor.CYAN + ConsoleColor.BOLD,
                "\n=============================================="));
        System.out.println(ConsoleColor.color(ConsoleColor.CYAN + ConsoleColor.BOLD,
                "     VEHICLE RENTAL MANAGEMENT SYSTEM"));
        System.out.println(ConsoleColor.color(ConsoleColor.CYAN + ConsoleColor.BOLD,
                "=============================================="));
        do {
            System.out.println("\n" + ConsoleColor.color(ConsoleColor.BLUE + ConsoleColor.BOLD,
                    "============== MAIN MENU =============="));
            printMenuChoice(1, "View Available Vehicles");
            printMenuChoice(2, "Rent Vehicle");
            printMenuChoice(3, "Return Vehicle");
            printMenuChoice(4, "Cancel Booking");
            printMenuChoice(5, "Customer Rental History");
            printMenuChoice(6, "Vehicle Maintenance");
            printMenuChoice(7, "Generate Invoice");
            printMenuChoice(8, "Exit");
            choice = InputUtil.readInt(ConsoleColor.color(ConsoleColor.YELLOW + ConsoleColor.BOLD, "Enter your choice: "));
            switch (choice) {
                case 1: vehicleManager.displayAvailableVehicles(); break;
                case 2: rentVehicle(); break;
                case 3: returnVehicle(); break;
                case 4: cancelBooking(); break;
                case 5: showHistory(); break;
                case 6: maintenanceMenu(); break;
                case 7: generateInvoice(); break;
                case 8: monitor.stopMonitor(); System.out.println("Thank you for using the system."); break;
                default: System.out.println(ConsoleColor.color(ConsoleColor.RED, "Invalid choice. Please select 1 to 8."));
            }
        } while (choice != 8);
    }

    private static void printMenuChoice(int number, String text) {
        System.out.println(ConsoleColor.color(ConsoleColor.YELLOW, number + ". " + text));
    }

    private static void rentVehicle() {
        String name;
        do { name = InputUtil.readNonEmpty("Enter customer name: "); if (!Validation.isValidName(name)) System.out.println("Invalid name."); } while (!Validation.isValidName(name));
        int age; do { age = InputUtil.readInt("Enter age: "); if (!Validation.isValidAge(age)) System.out.println("Age must be between 18 and 70."); } while (!Validation.isValidAge(age));
        String mobile; do { mobile = InputUtil.readNonEmpty("Enter 10-digit mobile: "); if (!Validation.isValidMobile(mobile)) System.out.println("Invalid mobile number."); } while (!Validation.isValidMobile(mobile));
        String license; do { license = InputUtil.readNonEmpty("Enter driving license: "); if (!Validation.isValidLicense(license)) System.out.println("Invalid license."); } while (!Validation.isValidLicense(license));
        Customer customer = new Customer(nextCustomerId++, name, age, mobile, license);

        System.out.println("\n========================================");
        System.out.println("        CUSTOMER REGISTRATION");
        System.out.println("========================================");
        System.out.println("Customer ID : " + customer.getCustomerId());
        System.out.println("Customer Name: " + customer.getName());
        System.out.println("Please remember this Customer ID for rental history.");
        System.out.println("========================================");

        vehicleManager.displayAvailableVehicles();
        Vehicle vehicle = vehicleManager.findVehicle(InputUtil.readInt("Enter Vehicle ID: "));
        if (vehicle == null || !"AVAILABLE".equals(vehicle.getStatus())) { System.out.println("Vehicle not available."); return; }
        int days; do { days = InputUtil.readInt("Enter rental days (1-30): "); if (!Validation.isValidRentalDays(days)) System.out.println("Rental days must be 1-30."); } while (!Validation.isValidRentalDays(days));
        Booking booking = bookingManager.createBooking(customer, vehicle, days);
        if (booking != null) {
            System.out.println("\nIMPORTANT: Your Customer ID is " + customer.getCustomerId() + ".");
            System.out.println("Use this ID in Main Menu option 5 to view rental history.");

            // Generate the invoice immediately after booking.
            Invoice.printInvoice(booking);

            // Collect the rental payment immediately after the invoice.
            collectBookingPayment(booking, "Initial Rental Payment");

            // Show the updated invoice after successful payment.
            Invoice.printInvoice(booking);

            new NotificationThread("Booking " + booking.getBookingId() + " created for " + customer.getName()).start();
        }
    }

    private static void returnVehicle() {
        int bookingId = InputUtil.readInt("Enter Booking ID: ");
        Booking booking = bookingManager.findBooking(bookingId);
        if (booking == null) { System.out.println("Booking not found."); return; }
        booking.displayBooking();
        boolean damaged = InputUtil.readString("Is the vehicle damaged? (yes/no): ").equalsIgnoreCase("yes");
        String description = "None"; double damageCost = 0;
        if (damaged) { description = InputUtil.readNonEmpty("Describe the damage: "); do { damageCost = InputUtil.readDouble("Enter damage/repair charge: Rs."); } while (!Validation.isValidAmount(damageCost)); }
        bookingManager.returnVehicle(bookingId, damaged, description, damageCost);

        double balanceDue = booking.getBalanceDue();
        if (balanceDue > 0) {
            System.out.printf("\nAdditional amount due after return: Rs.%.2f%n", balanceDue);
            collectBookingPayment(booking, "Additional Return Charges");
        } else {
            System.out.println("\nNo additional payment is due.");
        }
        Invoice.printInvoice(booking);

        // Refresh the available-vehicle list immediately after a return.
        System.out.println("\n========== VEHICLE STATUS AFTER RETURN ==========");
        if (damaged) {
            System.out.println("Vehicle ID " + booking.getVehicle().getVehicleId()
                    + " is UNDER_MAINTENANCE because damage was reported.");
            System.out.println("Complete the maintenance from Main Menu option 6.");
        } else {
            System.out.println("Vehicle ID " + booking.getVehicle().getVehicleId()
                    + " has been returned and is now AVAILABLE.");
        }
        vehicleManager.displayAvailableVehicles();
    }

    private static void cancelBooking() {
        int bookingId = InputUtil.readInt("Enter Booking ID: ");
        Booking booking = bookingManager.findBooking(bookingId);
        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        booking.displayBooking();
        String confirm = InputUtil.readString("Confirm cancellation? (yes/no): ");
        if (!"yes".equalsIgnoreCase(confirm)) {
            System.out.println("Cancellation aborted. Booking remains active.");
            return;
        }

        booking = bookingManager.cancelBooking(bookingId);
        if (booking == null) return;

        // If the customer already paid, refund the paid amount minus the Rs.500 cancellation fee.
        double refundAmount = booking.getRefundAmount();
        if (refundAmount > 0) {
            System.out.println("\n========== CANCELLATION REFUND ==========");
            System.out.printf("Amount Paid       : Rs.%.2f%n", booking.getAmountPaid());
            System.out.printf("Cancellation Fee  : Rs.%.2f%n", booking.getCancellationCharge());
            System.out.printf("Refund Amount     : Rs.%.2f%n", refundAmount);
            System.out.println("Refund will be made to the original payment method: " + booking.getPaymentMethod());
            refundManager.processRefund(booking, refundAmount, booking.getPaymentMethod());
        } else if (booking.getBalanceDue() > 0) {
            System.out.printf("\nCancellation fee still due: Rs.%.2f%n", booking.getBalanceDue());
            collectBookingPayment(booking, "Cancellation Fee");
        }

        Invoice.printInvoice(booking);
        vehicleManager.displayAvailableVehicles();
    }
    private static void showHistory() {
        System.out.println("\n========== CUSTOMER RENTAL HISTORY ==========");
        System.out.println("Enter the Customer ID shown when the customer was registered/booked.");
        int customerId = InputUtil.readInt("Enter Customer ID: ");
        bookingManager.displayCustomerHistory(customerId);
    }

    private static void maintenanceMenu() {
        bookingManager.displayMaintenanceVehicles();
        int id = InputUtil.readInt("Enter Maintenance ID to complete (0 to go back): ");
        if (id != 0) {
            bookingManager.completeMaintenance(id);
            System.out.println("\n========== AVAILABLE VEHICLES AFTER MAINTENANCE ==========");
            vehicleManager.displayAvailableVehicles();
        }
    }

    private static void generateInvoice() {
        Booking booking = bookingManager.findBooking(InputUtil.readInt("Enter Booking ID: "));
        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        Invoice.printInvoice(booking);

        // Safety check: if an older/unpaid booking has a balance, ask for payment.
        if (booking.getBalanceDue() > 0) {
            System.out.printf("\nBalance due: Rs.%.2f%n", booking.getBalanceDue());
            collectBookingPayment(booking, "Outstanding Invoice Amount");
            Invoice.printInvoice(booking);
        }
    }

    private static void collectBookingPayment(Booking booking, String purpose) {
        double amountDue = booking.getBalanceDue();
        if (amountDue <= 0) {
            System.out.println("Payment already completed for this booking.");
            return;
        }

        System.out.printf("\n========== PAYMENT REQUIRED ==========%n");
        System.out.printf("Booking ID : %d%n", booking.getBookingId());
        System.out.printf("Amount Due : Rs.%.2f%n", amountDue);
        System.out.println(ConsoleColor.color(ConsoleColor.CYAN + ConsoleColor.BOLD, "Select Payment Method:"));
        printMenuChoice(1, "Cash");
        printMenuChoice(2, "UPI");
        printMenuChoice(3, "Debit Card");
        printMenuChoice(4, "Credit Card");

        int choice;
        do {
            choice = InputUtil.readInt("Enter payment method (1-4): ");
            if (choice < 1 || choice > 4) System.out.println("Invalid payment method. Please select 1-4.");
        } while (choice < 1 || choice > 4);

        String method;
        switch (choice) {
            case 1: method = "Cash"; break;
            case 2: method = "UPI"; break;
            case 3: method = "Debit Card"; break;
            default: method = "Credit Card";
        }

        if (choice == 2) {
            String upiId;
            do {
                upiId = InputUtil.readNonEmpty("Enter UPI ID: ");
                if (!upiId.contains("@")) System.out.println("Invalid UPI ID. Example: customer@upi");
            } while (!upiId.contains("@"));
        } else if (choice == 3 || choice == 4) {
            String lastFour;
            do {
                lastFour = InputUtil.readNonEmpty("Enter last 4 digits of card: ");
                if (!lastFour.matches("\\d{4}")) System.out.println("Please enter exactly 4 digits.");
            } while (!lastFour.matches("\\d{4}"));
        }

        paymentManager.processPayment(booking, method, amountDue, purpose);
    }
}
