import java.util.*;

public class MovieTicketBooking {
    private static Scanner scanner = new Scanner(System.in);
    private static List<Movie> movies = new ArrayList<>();
    private static List<Booking> bookings = new ArrayList<>();
    private static int bookingIdCounter = 1000;

    public static void main(String[] args) {
        initializeMovies();

        System.out.println("========================================");
        System.out.println("   MOVIE TICKET BOOKING SYSTEM");
        System.out.println("========================================\n");

        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. View Available Movies");
            System.out.println("2. Book Tickets");
            System.out.println("3. View My Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("\nEnter your choice: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    viewMovies();
                    break;
                case 2:
                    bookTickets();
                    break;
                case 3:
                    viewBookings();
                    break;
                case 4:
                    cancelBooking();
                    break;
                case 5:
                    exit = true;
                    System.out.println("\nThank you for using Movie Ticket Booking System!");
                    System.out.println("Have a great day!");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please try again.");
            }
        }

        scanner.close();
    }

    private static void initializeMovies() {
        movies.add(new Movie(1, "Avengers: Endgame", "Action", 180, "10:00 AM, 2:00 PM, 6:00 PM", 250.0));
        movies.add(new Movie(2, "The Shawshank Redemption", "Drama", 142, "11:00 AM, 3:00 PM, 7:00 PM", 200.0));
        movies.add(new Movie(3, "Inception", "Sci-Fi", 148, "12:00 PM, 4:00 PM, 8:00 PM", 220.0));
        movies.add(new Movie(4, "The Dark Knight", "Action", 152, "1:00 PM, 5:00 PM, 9:00 PM", 230.0));
        movies.add(new Movie(5, "Interstellar", "Sci-Fi", 169, "10:30 AM, 2:30 PM, 6:30 PM", 240.0));
    }

    private static void viewMovies() {
        System.out.println("\n========================================");
        System.out.println("        AVAILABLE MOVIES");
        System.out.println("========================================");

        for (Movie movie : movies) {
            movie.displayDetails();
            System.out.println("----------------------------------------");
        }
    }

    private static void bookTickets() {
        System.out.println("\n========================================");
        System.out.println("         BOOK TICKETS");
        System.out.println("========================================");

        viewMovies();

        System.out.print("\nEnter Movie ID to book: ");
        int movieId = getIntInput();

        Movie selectedMovie = findMovieById(movieId);
        if (selectedMovie == null) {
            System.out.println("\nInvalid Movie ID!");
            return;
        }

        System.out.println("\nSelected: " + selectedMovie.getTitle());
        System.out.println("Available Show Times: " + selectedMovie.getShowTimes());
        System.out.print("\nEnter Show Time: ");
        scanner.nextLine(); // consume newline
        String showTime = scanner.nextLine();

        System.out.print("Enter number of tickets: ");
        int numberOfTickets = getIntInput();

        if (numberOfTickets <= 0 || numberOfTickets > 10) {
            System.out.println("\nInvalid number of tickets! (Maximum 10 per booking)");
            return;
        }

        System.out.print("Enter your name: ");
        scanner.nextLine(); // consume newline
        String userName = scanner.nextLine();

        System.out.print("Enter your phone number: ");
        String phoneNumber = scanner.nextLine();

        Theater theater = new Theater(selectedMovie.getTitle(), 10, 10);

        System.out.println("\n--- SEAT SELECTION ---");
        theater.displaySeats();

        List<String> selectedSeats = new ArrayList<>();
        System.out.println("\nEnter seats (e.g., A1, B5). Type 'done' when finished:");

        for (int i = 0; i < numberOfTickets; i++) {
            System.out.print("Seat " + (i + 1) + ": ");
            String seat = scanner.nextLine().trim().toUpperCase();

            if (seat.equals("DONE")) {
                if (selectedSeats.size() < numberOfTickets) {
                    System.out.println("Please select " + numberOfTickets + " seats!");
                    i--;
                    continue;
                }
                break;
            }

            if (theater.bookSeat(seat)) {
                selectedSeats.add(seat);
            } else {
                System.out.println("Invalid or already booked seat! Try again.");
                i--;
            }
        }

        double totalPrice = selectedMovie.getPrice() * numberOfTickets;

        User user = new User(userName, phoneNumber);
        Booking booking = new Booking(bookingIdCounter++, user, selectedMovie, showTime, selectedSeats, totalPrice);
        bookings.add(booking);

        System.out.println("\n========================================");
        System.out.println("      BOOKING CONFIRMED!");
        System.out.println("========================================");
        booking.displayBookingDetails();
    }

    private static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings found!");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("         YOUR BOOKINGS");
        System.out.println("========================================");

        for (Booking booking : bookings) {
            booking.displayBookingDetails();
            System.out.println("----------------------------------------");
        }
    }

    private static void cancelBooking() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings to cancel!");
            return;
        }

        viewBookings();

        System.out.print("\nEnter Booking ID to cancel: ");
        int bookingId = getIntInput();

        Booking toCancel = null;
        for (Booking booking : bookings) {
            if (booking.getBookingId() == bookingId) {
                toCancel = booking;
                break;
            }
        }

        if (toCancel != null) {
            bookings.remove(toCancel);
            System.out.println("\nBooking ID " + bookingId + " has been cancelled successfully!");
            System.out.println("Refund amount: Rs. " + toCancel.getTotalPrice());
        } else {
            System.out.println("\nBooking ID not found!");
        }
    }

    private static Movie findMovieById(int id) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }

    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
