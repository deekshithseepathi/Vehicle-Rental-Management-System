package vehicleRental;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Invoice {
    public static void printInvoice(Booking booking) {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        String border = "========================================";
        System.out.println("\n" + ConsoleColor.color(ConsoleColor.MAGENTA + ConsoleColor.BOLD, border));
        System.out.println(ConsoleColor.color(ConsoleColor.MAGENTA + ConsoleColor.BOLD, "              RENTAL INVOICE"));
        System.out.println(ConsoleColor.color(ConsoleColor.MAGENTA + ConsoleColor.BOLD, border));
        System.out.println("Invoice Date : " + LocalDateTime.now().format(f));
        System.out.println("Booking ID   : " + booking.getBookingId());
        System.out.println("Customer ID  : " + booking.getCustomer().getCustomerId());
        System.out.println("Customer     : " + booking.getCustomer().getName());
        System.out.println("Vehicle      : " + booking.getVehicle().getVehicleNumber());
        System.out.println(ConsoleColor.color(ConsoleColor.MAGENTA, "----------------------------------------"));
        System.out.printf("Rental       : %s%n", money(booking.getRentalAmount(), ConsoleColor.WHITE));
        System.out.printf("Late Charge  : %s%n", money(booking.getLateCharge(), ConsoleColor.YELLOW));
        System.out.printf("Damage       : %s%n", money(booking.getDamageCharge(), ConsoleColor.YELLOW));
        System.out.printf("Cancellation : %s%n", money(booking.getCancellationCharge(), ConsoleColor.YELLOW));
        System.out.println(ConsoleColor.color(ConsoleColor.MAGENTA, "----------------------------------------"));
        System.out.printf("TOTAL        : %s%n", money(booking.getTotalAmount(), ConsoleColor.GREEN + ConsoleColor.BOLD));
        System.out.printf("AMOUNT PAID  : %s%n", money(booking.getAmountPaid(), ConsoleColor.GREEN));
        if ("CANCELLED".equals(booking.getStatus())) {
            System.out.printf("REFUND       : %s%n", money(booking.getAmountRefunded(), ConsoleColor.CYAN));
            System.out.printf("REFUND DUE   : %s%n", money(booking.getRefundAmount(), ConsoleColor.CYAN + ConsoleColor.BOLD));
        }
        String balanceColor = booking.getBalanceDue() > 0 ? ConsoleColor.RED + ConsoleColor.BOLD : ConsoleColor.GREEN + ConsoleColor.BOLD;
        System.out.printf("BALANCE DUE  : %s%n", money(booking.getBalanceDue(), balanceColor));
        System.out.println("PAYMENT TYPE : " + ConsoleColor.color(ConsoleColor.CYAN, booking.getPaymentMethod()));
        String statusColor = "ACTIVE".equals(booking.getStatus()) || "RETURNED".equals(booking.getStatus())
                ? ConsoleColor.GREEN : ("CANCELLED".equals(booking.getStatus()) ? ConsoleColor.YELLOW : ConsoleColor.RED);
        System.out.println("STATUS       : " + ConsoleColor.color(statusColor + ConsoleColor.BOLD, booking.getStatus()));
        System.out.println(ConsoleColor.color(ConsoleColor.MAGENTA + ConsoleColor.BOLD, border));
    }

    private static String money(double amount, String color) {
        return ConsoleColor.color(color, String.format("Rs.%.2f", amount));
    }
}
