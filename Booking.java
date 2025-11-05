import java.util.*;

public class Booking {
    private int bookingId;
    private User user;
    private Movie movie;
    private String showTime;
    private List<String> seats;
    private double totalPrice;
    private Date bookingDate;

    public Booking(int bookingId, User user, Movie movie, String showTime, List<String> seats, double totalPrice) {
        this.bookingId = bookingId;
        this.user = user;
        this.movie = movie;
        this.showTime = showTime;
        this.seats = new ArrayList<>(seats);
        this.totalPrice = totalPrice;
        this.bookingDate = new Date();
    }

    public int getBookingId() {
        return bookingId;
    }

    public User getUser() {
        return user;
    }

    public Movie getMovie() {
        return movie;
    }

    public String getShowTime() {
        return showTime;
    }

    public List<String> getSeats() {
        return new ArrayList<>(seats);
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public void displayBookingDetails() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer Name: " + user.getName());
        System.out.println("Phone: " + user.getPhoneNumber());
        System.out.println("Movie: " + movie.getTitle());
        System.out.println("Show Time: " + showTime);
        System.out.println("Seats: " + String.join(", ", seats));
        System.out.println("Number of Tickets: " + seats.size());
        System.out.println("Total Price: Rs. " + totalPrice);
        System.out.println("Booking Date: " + bookingDate);
    }
}
