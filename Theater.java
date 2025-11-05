import java.util.*;

public class Theater {
    private String movieName;
    private int rows;
    private int seatsPerRow;
    private Map<String, Boolean> seats; // seat number -> availability

    public Theater(String movieName, int rows, int seatsPerRow) {
        this.movieName = movieName;
        this.rows = rows;
        this.seatsPerRow = seatsPerRow;
        this.seats = new HashMap<>();
        initializeSeats();
    }

    private void initializeSeats() {
        for (int i = 0; i < rows; i++) {
            char rowLetter = (char) ('A' + i);
            for (int j = 1; j <= seatsPerRow; j++) {
                String seatNumber = rowLetter + String.valueOf(j);
                seats.put(seatNumber, true); // true = available
            }
        }
    }

    public void displaySeats() {
        System.out.println("\n--- SCREEN ---");
        System.out.println("===========================================\n");

        System.out.print("   ");
        for (int j = 1; j <= seatsPerRow; j++) {
            System.out.printf("%3d", j);
        }
        System.out.println("\n");

        for (int i = 0; i < rows; i++) {
            char rowLetter = (char) ('A' + i);
            System.out.print(rowLetter + "  ");

            for (int j = 1; j <= seatsPerRow; j++) {
                String seatNumber = rowLetter + String.valueOf(j);
                if (seats.get(seatNumber)) {
                    System.out.print(" O "); // Available
                } else {
                    System.out.print(" X "); // Booked
                }
            }
            System.out.println();
        }

        System.out.println("\nO = Available  |  X = Booked");
    }

    public boolean bookSeat(String seatNumber) {
        seatNumber = seatNumber.toUpperCase();

        if (!seats.containsKey(seatNumber)) {
            return false; // Invalid seat
        }

        if (!seats.get(seatNumber)) {
            return false; // Already booked
        }

        seats.put(seatNumber, false); // Mark as booked
        return true;
    }

    public boolean isSeatAvailable(String seatNumber) {
        return seats.getOrDefault(seatNumber.toUpperCase(), false);
    }

    public String getMovieName() {
        return movieName;
    }
}
