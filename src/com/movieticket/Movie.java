
package com.movieticket;

public class Movie {

    private int movieId;
    private String name;
    private String genre;
    private double ticketPrice;

    public Movie(int movieId, String name,
                 String genre, double ticketPrice) {
        this.movieId = movieId;
        this.name = name;
        this.genre = genre;
        this.ticketPrice = ticketPrice;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void displayMovie() {
        System.out.println(movieId + " | " + name +
                " | " + genre + " | Rs." + ticketPrice);
    }
}
