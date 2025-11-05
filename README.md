# Movie Ticket Booking System - Console Application

A simple console-based movie ticket booking system built in Java for learning purposes.

## Project Overview

This mini project demonstrates a movie ticket booking system with features like viewing movies, booking tickets with seat selection, viewing bookings, and canceling reservations.

## Files Included

- `MovieTicketBooking.java` - Main application file
- `Movie.java` - Movie entity class
- `Theater.java` - Theater and seat management
- `Booking.java` - Booking details handler
- `User.java` - User information class

## How to Run (Without Installing Java)

Since you don't have a Java environment installed locally, you can run this project using online Java compilers:

### Option 1: Using Replit (Recommended)

1. Go to [replit.com](https://replit.com)
2. Click "Create Repl"
3. Select "Java" as the language
4. Upload all 5 `.java` files
5. Set `MovieTicketBooking.java` as the main file
6. Click the "Run" button

### Option 2: Using OnlineGDB

1. Go to [onlinegdb.com](https://www.onlinegdb.com/online_java_compiler)
2. Delete the default code
3. Copy the content of `MovieTicketBooking.java` first
4. Click on the "+" icon to add more files
5. Add the remaining 4 files (Movie.java, Theater.java, Booking.java, User.java)
6. Click "Run" button

### Option 3: Using JDoodle

1. Go to [jdoodle.com/online-java-compiler](https://www.jdoodle.com/online-java-compiler)
2. Follow similar steps as OnlineGDB

## How to Run (If You Have Java Installed)

If you decide to install Java later, follow these steps:

### 1. Compile all files
```bash
javac MovieTicketBooking.java Movie.java Theater.java Booking.java User.java
```

### 2. Run the main application
```bash
java MovieTicketBooking
```

## Features

### 1. View Available Movies
- Browse through 5 pre-loaded movies
- See movie details: title, genre, duration, show times, and price

### 2. Book Tickets
- Select a movie by ID
- Choose show time
- Enter number of tickets (max 10 per booking)
- Provide customer details (name and phone)
- Interactive seat selection with visual seat map
- Get booking confirmation with unique Booking ID

### 3. View My Bookings
- See all your bookings
- View booking details including seats and total price

### 4. Cancel Booking
- Cancel any booking using Booking ID
- Get refund confirmation

## Sample Usage Flow

```
1. Start the application
2. Choose option 1 to view available movies
3. Choose option 2 to book tickets
4. Select movie ID (e.g., 1 for Avengers)
5. Enter show time (e.g., 2:00 PM)
6. Enter number of tickets (e.g., 2)
7. Enter your name and phone number
8. View the seat map and select seats (e.g., A1, A2)
9. Get booking confirmation
10. Choose option 3 to view your bookings
```

## Pre-loaded Movies

1. **Avengers: Endgame** - Action, 180 min, Rs. 250
   - Show times: 10:00 AM, 2:00 PM, 6:00 PM

2. **The Shawshank Redemption** - Drama, 142 min, Rs. 200
   - Show times: 11:00 AM, 3:00 PM, 7:00 PM

3. **Inception** - Sci-Fi, 148 min, Rs. 220
   - Show times: 12:00 PM, 4:00 PM, 8:00 PM

4. **The Dark Knight** - Action, 152 min, Rs. 230
   - Show times: 1:00 PM, 5:00 PM, 9:00 PM

5. **Interstellar** - Sci-Fi, 169 min, Rs. 240
   - Show times: 10:30 AM, 2:30 PM, 6:30 PM

## Seat Layout

The theater has 10 rows (A-J) with 10 seats per row (1-10):
- Total seats: 100
- Seat format: Row Letter + Seat Number (e.g., A1, B5, J10)
- Visual indicator: O = Available, X = Booked

## Limitations

- No database: All data is stored in memory and will be lost when the program exits
- Single theater: All movies share the same theater layout
- No payment integration: This is a console-based mini project
- No user authentication: Anyone can view/cancel any booking

## Project Purpose

This is a mini project designed for learning Java concepts including:
- Object-Oriented Programming (Classes and Objects)
- Collections (ArrayList, HashMap)
- User Input Handling (Scanner)
- Console-based UI
- Data Management

## Notes

- Maximum 10 tickets can be booked per transaction
- Booking IDs start from 1000 and increment automatically
- All prices are in Indian Rupees (Rs.)
- The application runs in a loop until you choose to exit

---

**Enjoy booking your movie tickets!**
