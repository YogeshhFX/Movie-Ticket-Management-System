
package com.movieticket;

public class Seat {

    private int seatNumber;
    private boolean booked;

    public Seat(int seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    public boolean reserve() {
        if (booked) {
            return false;
        }

        booked = true;
        return true;
    }

    public void release() {
        booked = false;
    }
}
