
import java.util.Scanner;
public class MovieBooking {
    static Scanner sc = new Scanner(System.in);
    static String[] movies = {
        "Avatar 3",
        "Avengers",
        "Spider-Man",
        "Jumanji"
    };
    static int[] prices = {200, 250, 180, 150};
    static int totalTickets = 0;
    static double totalAmount = 0;
    static void displayMovies() {
        System.out.println("\n----- AVAILABLE MOVIES -----");
        for (int i = 0; i < movies.length; i++) {
            System.out.println((i + 1) + ". " + movies[i]
                    + " - Rs." + prices[i]);
        }
    }
    static void bookTicket() {
        displayMovies();
        System.out.print("\nSelect movie number: ");
        int choice = sc.nextInt();
        if (choice < 1 || choice > movies.length) {
            System.out.println("Invalid movie selection!");
            return;
        }
        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();
        if (tickets <= 0) {
            System.out.println("Invalid ticket count!");
            return;
        }
        int amount = prices[choice - 1] * tickets;
        System.out.println("\n----- BOOKING DETAILS -----");
        System.out.println("Movie: " + movies[choice - 1]);
        System.out.println("Tickets: " + tickets);
        System.out.println("Price per ticket: Rs." + prices[choice - 1]);
        System.out.println("Total amount: Rs." + amount);
        System.out.print("Confirm booking? (1.Yes / 2.No): ");
        int confirm = sc.nextInt();
        if (confirm == 1) {
            totalTickets += tickets;
            totalAmount += amount;
            System.out.println("Ticket booked successfully!");
        } else {
            System.out.println("Booking cancelled.");
        }
    }
    static void viewSummary() {
        System.out.println("\n----- BOOKING SUMMARY -----");
        System.out.println("Total tickets booked: " + totalTickets);
        System.out.println("Total amount: Rs." + totalAmount);
    }
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== MOVIE TICKET BOOKING =====");
            System.out.println("1. View Movies");
            System.out.println("2. Book Ticket");
            System.out.println("3. View Booking Summary");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    displayMovies();
                    break;
                case 2:
                    bookTicket();
                    break;
                case 3:
                    viewSummary();
                    break;
                case 4:
                    System.out.println("Thank you for using Movie Booking System!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
        sc.close();
    }
}

