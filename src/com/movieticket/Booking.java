
package com.movieticket;

public class Booking {

    private int bookingId;
    private Customer customer;
    private Show show;
    private Seat seat;
    private double amount;
    private boolean active;

    public Booking(int bookingId, Customer customer,
                   Show show, Seat seat, double amount) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.show = show;
        this.seat = seat;
        this.amount = amount;
        this.active = true;
    }

    public int getBookingId() {
        return bookingId;
    }

    public boolean isActive() {
        return active;
    }

    public void cancel() {
        if (active) {
            seat.release();
            active = false;
            System.out.println("Booking cancelled successfully!");
        }
    }

    public void displayBooking() {
        System.out.println("\n------ BOOKING DETAILS ------");
        System.out.println("Booking ID: " + bookingId);
        customer.displayDetails();
        System.out.println("Movie: " + show.getMovie().getName());
        System.out.println("Show: " + show.getTime());
        System.out.println("Seat: " + seat.getSeatNumber());
        System.out.println("Amount: Rs." + amount);
        System.out.println("Status: " +
                (active ? "Confirmed" : "Cancelled"));
    }
}
