import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ReservationSystem system = new ReservationSystem();

        System.out.println("==========================================");
        System.out.println("   WELCOME TO RAILWAY RESERVATION SYSTEM  ");
        System.out.println("==========================================");

        while (true) {
            printMenu();
            int choice = readInt("Enter your choice (1-5): ");

            switch (choice) {
                case 1:
                    system.viewTrains();
                    break;
                case 2:
                    system.viewTrains();
                    int trainNo = readInt("\nEnter Train Number: ");
                    if (system.findTrain(trainNo) == null) {
                        System.out.println("\n[Error] Train number " + trainNo + " not found.");
                        break;
                    }
                    System.out.print("Enter Passenger Name: ");
                    String name = scanner.nextLine().trim();
                    int age = readInt("Enter Passenger Age: ");
                    int seats = readInt("Enter Number of Seats: ");
                    system.bookTicket(trainNo, name, age, seats);
                    break;
                case 3:
                    int pnr = readInt("\nEnter PNR Number to cancel: ");
                    system.cancelTicket(pnr);
                    break;
                case 4:
                    system.viewMyBookings();
                    break;
                case 5:
                    System.out.println("\nThank you for using the Railway Reservation System. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("\n[Error] Invalid choice. Please enter a number between 1 and 5.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n+----------------------------------------+");
        System.out.println("|               MAIN MENU                |");
        System.out.println("+----------------------------------------+");
        System.out.println("| 1. View Available Trains               |");
        System.out.println("| 2. Book a Ticket                       |");
        System.out.println("| 3. Cancel a Ticket                     |");
        System.out.println("| 4. View All Bookings                   |");
        System.out.println("| 5. Exit                                |");
        System.out.println("+----------------------------------------+");
    }

    // Safely reads an integer so typing letters never crashes the app
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("[Error] Please enter a valid number.");
            }
        }
    }
}
