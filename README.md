# Railway Reservation System (Core Java)

A simple, clean console-based Railway Reservation System built using pure Core Java with zero external libraries or databases. It supports viewing train schedules, booking tickets with PNR generation, cancelling reservations, and persisting bookings to a local text file.

## Features

- **View Available Trains:** Displays pre-loaded trains, routes, real-time seat availability, and fares in aligned console tables.
- **Book Tickets:** Validates train numbers and seat availability, generates a sequential PNR starting at `1001`, deducts seats, and prints a formatted ticket receipt.
- **Cancel Tickets:** Cancels a reservation by PNR, prevents duplicate cancellations, and restores seats to the corresponding train.
- **View All Bookings:** Lists all confirmed and cancelled tickets in a structured table.
- **File Persistence:** Automatically saves and reloads ticket records in `bookings.txt` using `java.io` so bookings and seat counts persist across restarts.
- **Input Validation:** Safely handles non-numeric input without crashing.

## Project Structure

| File | Responsibility |
| :--- | :--- |
| `src/Train.java` | Data model for train details, fare, and seat booking/cancellation methods |
| `src/Ticket.java` | Data model for passenger booking details, PNR, total fare, and status |
| `src/ReservationSystem.java` | Core engine managing trains, bookings, cancellations, receipts, and `bookings.txt` I/O |
| `src/Main.java` | Console menu loop and safe user input handling |
| `bookings.txt` | Auto-generated file storing persisted ticket records |

## Prerequisites

- **Java Development Kit (JDK):** Java 8 or higher (tested with JDK 21)
- **IDE (Optional):** VS Code with **Extension Pack for Java**

## How to Run

1. Open a terminal in the `RailwayReservation` project root folder.
2. Compile all Java source files:

   ```bash
   javac src/*.java
   ```

3. Run the application:

   ```bash
   java -cp src Main
   ```

4. Use the numbered menu (`1`–`5`) to view trains, book tickets, cancel by PNR, or view all bookings.
