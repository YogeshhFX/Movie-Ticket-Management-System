
package com.movieticket;

import java.util.ArrayList;

public class Show {

    private int showId;
    private Movie movie;
    private String time;
    private ArrayList<Seat> seats;

    public Show(int showId, Movie movie, String time) {
        this.showId = showId;
        this.movie = movie;
        this.time = time;

        seats = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            seats.add(new Seat(i));
        }
    }

    public int getShowId() {
        return showId;
    }

    public Movie getMovie() {
        return movie;
    }

    public String getTime() {
        return time;
    }

    public ArrayList<Seat> getSeats() {
        return seats;
    }

    public Seat getSeat(int number) {
        for (Seat s : seats) {
            if (s.getSeatNumber() == number) {
                return s;
            }
        }
        return null;
    }

    public void displaySeats() {
        System.out.println("\nSeat Availability");

        for (Seat s : seats) {
            String status = s.isBooked() ? "Booked" : "Available";
            System.out.println("Seat " + s.getSeatNumber()
                    + " : " + status);
        }
    }

    public void displayShow() {
        System.out.println(showId + " | " +
                movie.getName() + " | " + time);
    }
}
