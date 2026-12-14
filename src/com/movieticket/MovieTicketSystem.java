
package com.movieticket;

import java.util.ArrayList;

public class MovieTicketSystem {

    private ArrayList<Movie> movies = new ArrayList<>();
    private ArrayList<Show> shows = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();

    private int bookingCounter = 1001;

    public MovieTicketSystem() {

        Movie m1 = new Movie(1, "Leo", "Action", 180);
        Movie m2 = new Movie(2, "Interstellar", "Sci-Fi", 200);
        Movie m3 = new Movie(3, "Jersey", "Drama", 150);

        movies.add(m1);
        movies.add(m2);
        movies.add(m3);

        shows.add(new Show(101, m1, "10:00 AM"));
        shows.add(new Show(102, m1, "6:00 PM"));
        shows.add(new Show(103, m2, "2:00 PM"));
        shows.add(new Show(104, m3, "7:00 PM"));
    }

    public void displayMovies() {
        System.out.println("\n------ AVAILABLE MOVIES ------");

        for (Movie m : movies) {
            m.displayMovie();
        }
    }

    public void displayShows() {
        System.out.println("\n------ AVAILABLE SHOWS ------");

        for (Show s : shows) {
            s.displayShow();
        }
    }

    public Show findShow(int id) {
        for (Show s : shows) {
            if (s.getShowId() == id) {
                return s;
            }
        }
        return null;
    }

    public void bookTicket(Customer customer, int showId,
                           int seatNumber, Payment payment) {

        Show show = findShow(showId);

        if (show == null) {
            System.out.println("Invalid show ID!");
            return;
        }

        Seat seat = show.getSeat(seatNumber);

        if (seat == null) {
            System.out.println("Invalid seat number!");
            return;
        }

        if (!seat.reserve()) {
            System.out.println("Seat already booked!");
            return;
        }

        double amount = show.getMovie().getTicketPrice();

        if (payment.pay(amount)) {

            Booking booking = new Booking(
                    bookingCounter++, customer,
                    show, seat, amount);

            bookings.add(booking);

            System.out.println("\nTicket booked successfully!");
            booking.displayBooking();

        } else {
            seat.release();
            System.out.println("Payment failed. Seat released.");
        }
    }

    public void displayBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found!");
            return;
        }

        for (Booking b : bookings) {
            b.displayBooking();
        }
    }

    public void cancelBooking(int id) {

        for (Booking b : bookings) {
            if (b.getBookingId() == id) {

                if (!b.isActive()) {
                    System.out.println("Booking already cancelled!");
                    return;
                }

                b.cancel();
                return;
            }
        }

        System.out.println("Booking ID not found!");
    }

    public void displaySeats(int showId) {
        Show show = findShow(showId);

        if (show == null) {
            System.out.println("Invalid show ID!");
            return;
        }

        show.displaySeats();
    }
}
