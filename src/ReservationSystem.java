import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationSystem {
    private static final String FILE_NAME = "bookings.txt";
    private List<Train> trains = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();
    private int nextPnr = 1001;

    public ReservationSystem() {
        trains.add(new Train(12002, "Shatabdi Express", "New Delhi", "Bhopal", 50, 1250.00));
        trains.add(new Train(12952, "Rajdhani Express", "Mumbai", "New Delhi", 60, 2400.00));
        trains.add(new Train(12245, "Duronto Express", "Howrah", "Bengaluru", 40, 1850.00));
        trains.add(new Train(22436, "Vande Bharat", "New Delhi", "Varanasi", 45, 1750.00));
        trains.add(new Train(12909, "Garib Rath", "Mumbai", "Jaipur", 70, 950.00));

        loadBookings();
    }

    public void viewTrains() {
        System.out.println("\n+-------+--------------------+---------------+---------------+-----------+------------+");
        System.out.printf("| %-5s | %-18s | %-13s | %-13s | %-9s | %-10s |\n",
                "No.", "Train Name", "From", "To", "Available", "Fare (Rs.)");
        System.out.println("+-------+--------------------+---------------+---------------+-----------+------------+");

        for (Train t : trains) {
            System.out.printf("| %-5d | %-18s | %-13s | %-13s | %-9d | %-10.2f |\n",
                    t.getTrainNumber(), t.getTrainName(), t.getSource(),
                    t.getDestination(), t.getAvailableSeats(), t.getFare());
        }
        System.out.println("+-------+--------------------+---------------+---------------+-----------+------------+");
    }

    public Train findTrain(int trainNumber) {
        for (Train t : trains) {
            if (t.getTrainNumber() == trainNumber) {
                return t;
            }
        }
        return null;
    }

    public void bookTicket(int trainNumber, String passengerName, int age, int seats) {
        Train train = findTrain(trainNumber);
        if (train == null) {
            System.out.println("\n[Error] Train number " + trainNumber + " not found.");
            return;
        }
        if (seats <= 0) {
            System.out.println("\n[Error] Please enter at least 1 seat.");
            return;
        }
        if (!train.bookSeats(seats)) {
            System.out.println("\n[Error] Only " + train.getAvailableSeats() + " seat(s) available on " + train.getTrainName() + ".");
            return;
        }

        double totalFare = seats * train.getFare();
        Ticket ticket = new Ticket(nextPnr++, passengerName, age, trainNumber, train.getTrainName(), seats, totalFare);
        tickets.add(ticket);
        saveBookings();
        printReceipt(ticket);
    }

    public void cancelTicket(int pnr) {
        for (Ticket ticket : tickets) {
            if (ticket.getPnr() == pnr) {
                if (ticket.getStatus().equals("CANCELLED")) {
                    System.out.println("\n[Info] Ticket PNR " + pnr + " is already cancelled.");
                    return;
                }
                ticket.cancel();
                Train train = findTrain(ticket.getTrainNumber());
                if (train != null) {
                    train.cancelSeats(ticket.getSeatsBooked());
                }
                saveBookings();
                System.out.println("\n[Success] Ticket PNR " + pnr + " cancelled. " + ticket.getSeatsBooked() + " seat(s) restored.");
                return;
            }
        }
        System.out.println("\n[Error] No ticket found with PNR " + pnr + ".");
    }

    public void viewMyBookings() {
        if (tickets.isEmpty()) {
            System.out.println("\n[Info] No bookings found yet.");
            return;
        }

        System.out.println("\n+------+--------------------+-------+--------------------+-------+------------+-----------+");
        System.out.printf("| %-4s | %-18s | %-5s | %-18s | %-5s | %-10s | %-9s |\n",
                "PNR", "Passenger", "Age", "Train", "Seats", "Total(Rs.)", "Status");
        System.out.println("+------+--------------------+-------+--------------------+-------+------------+-----------+");

        for (Ticket tk : tickets) {
            System.out.printf("| %-4d | %-18s | %-5d | %-18s | %-5d | %-10.2f | %-9s |\n",
                    tk.getPnr(), tk.getPassengerName(), tk.getAge(),
                    tk.getTrainName(), tk.getSeatsBooked(), tk.getTotalFare(), tk.getStatus());
        }
        System.out.println("+------+--------------------+-------+--------------------+-------+------------+-----------+");
    }

    private void saveBookings() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Ticket tk : tickets) {
                String cleanName = tk.getPassengerName().replace("|", " ");
                writer.write(tk.getPnr() + "|" + cleanName + "|" + tk.getAge() + "|"
                        + tk.getTrainNumber() + "|" + tk.getTrainName() + "|"
                        + tk.getSeatsBooked() + "|" + tk.getTotalFare() + "|" + tk.getStatus());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("[Warning] Could not save bookings: " + e.getMessage());
        }
    }

    private void loadBookings() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 8) {
                    int pnr = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    int trainNo = Integer.parseInt(parts[3]);
                    String trainName = parts[4];
                    int seats = Integer.parseInt(parts[5]);
                    double fare = Double.parseDouble(parts[6]);
                    String status = parts[7];

                    Ticket tk = new Ticket(pnr, name, age, trainNo, trainName, seats, fare);
                    tk.setStatus(status);
                    tickets.add(tk);

                    if (pnr >= nextPnr) {
                        nextPnr = pnr + 1;
                    }
                    if ("CONFIRMED".equals(status)) {
                        Train train = findTrain(trainNo);
                        if (train != null) {
                            train.bookSeats(seats);
                        }
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("[Warning] Could not load previous bookings: " + e.getMessage());
        }
    }

    private void printReceipt(Ticket tk) {
        System.out.println("\n+----------------------------------------+");
        System.out.println("|         TICKET CONFIRMED               |");
        System.out.println("+----------------------------------------+");
        System.out.printf("| PNR Number   : %-23d |\n", tk.getPnr());
        System.out.printf("| Passenger    : %-23s |\n", tk.getPassengerName());
        System.out.printf("| Age          : %-23d |\n", tk.getAge());
        System.out.printf("| Train        : %-23s |\n", tk.getTrainNumber() + " - " + tk.getTrainName());
        System.out.printf("| Seats Booked : %-23d |\n", tk.getSeatsBooked());
        System.out.printf("| Total Fare   : Rs. %-19.2f |\n", tk.getTotalFare());
        System.out.printf("| Status       : %-23s |\n", tk.getStatus());
        System.out.println("+----------------------------------------+");
    }
}