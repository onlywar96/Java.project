public class Movie {
    private int id;
    private String title;
    private String genre;
    private int duration; // in minutes
    private String showTimes;
    private double price;

    public Movie(int id, String title, String genre, int duration, String showTimes, double price) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.showTimes = showTimes;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getDuration() {
        return duration;
    }

    public String getShowTimes() {
        return showTimes;
    }

    public double getPrice() {
        return price;
    }

    public void displayDetails() {
        System.out.println("Movie ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("Show Times: " + showTimes);
        System.out.println("Price: Rs. " + price + " per ticket");
    }
}
