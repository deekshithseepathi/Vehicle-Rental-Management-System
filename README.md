# Vehicle Rental Management System

A console-based Vehicle Rental Management System developed using Core Java. The application manages customers, vehicle bookings, rental payments, returns, cancellations, refunds and maintenance operations.

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- Multithreading
- Java Date and Time API
- Arrays and Collections of Objects (array-based storage)
- Exception Handling and Input Validation

## Features

- Customer registration with input validation
- Car and bike rental management
- Vehicle availability tracking
- Booking creation and rental history
- Rental payment processing simulation
- Multiple payment methods: Cash, UPI, Debit Card and Credit Card
- Vehicle return and overdue charges
- Booking cancellation and refund calculation
- Vehicle damage reporting and maintenance management
- Invoice generation
- Background overdue booking monitoring using threads
- Console-based coloured menu

## Project Structure

All Java source files belong to the `vehicleRental` package.

Main application class: `RentalApplication.java`

Other important classes:
- `Vehicle.java` – Base vehicle class
- `Car.java` and `Bike.java` – Vehicle subclasses
- `Customer.java` – Customer details
- `Booking.java` – Booking information
- `BookingManager.java` – Booking operations
- `PaymentManager.java` – Payment processing
- `RefundManager.java` – Refund handling
- `Maintenance.java` – Vehicle maintenance
- `Invoice.java` – Invoice generation

## How to Run

### Prerequisites
- Java JDK installed
- Terminal or command prompt

### Compile

Open the terminal inside the project folder and execute:

```bash
javac -d . *.java
```

### Run

```bash
java vehicleRental.RentalApplication
```

## Concepts Demonstrated

- Encapsulation
- Inheritance
- Polymorphism
- Method Overloading and Overriding
- Exception Handling
- Multithreading
- Input Validation
- Object-Oriented Design

## Note

This is an educational console-based project. Application records are maintained in memory during execution and are not persisted in a database. Payment processing is simulated.