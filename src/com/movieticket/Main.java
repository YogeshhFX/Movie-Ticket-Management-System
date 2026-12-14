
package com.movieticket;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MovieTicketSystem system = new MovieTicketSystem();

        System.out.println("================================");
        System.out.println("  MOVIE TICKET MANAGEMENT SYSTEM");
        System.out.println("================================");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        Customer customer = new Customer(1, name, phone);

        int choice;

        do {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. View Movies");
            System.out.println("2. View Shows");
            System.out.println("3. View Seats");
            System.out.println("4. Book Ticket");
            System.out.println("5. View Bookings");
            System.out.println("6. Cancel Ticket");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    system.displayMovies();
                    break;

                case 2:
                    system.displayShows();
                    break;

                case 3:
                    System.out.print("Enter Show ID: ");
                    int sid = Integer.parseInt(sc.nextLine());
                    system.displaySeats(sid);
                    break;

                case 4:
                    system.displayShows();

                    System.out.print("Enter Show ID: ");
                    int showId = Integer.parseInt(sc.nextLine());

                    system.displaySeats(showId);

                    System.out.print("Enter Seat Number: ");
                    int seat = Integer.parseInt(sc.nextLine());

                    System.out.println("1. Cash Payment");
                    System.out.println("2. UPI Payment");
                    System.out.print("Choose Payment: ");

                    int p = Integer.parseInt(sc.nextLine());

                    Payment payment = null;

                    if (p == 1) {
                        payment = new CashPayment();
                    } else if (p == 2) {
                        System.out.print("Enter UPI ID: ");
                        String upi = sc.nextLine();
                        payment = new UpiPayment(upi);
                    } else {
                        System.out.println("Invalid payment option!");
                        break;
                    }

                    system.bookTicket(customer, showId,
                            seat, payment);
                    break;

                case 5:
                    system.displayBookings();
                    break;

                case 6:
                    System.out.print("Enter Booking ID: ");
                    int bid = Integer.parseInt(sc.nextLine());
                    system.cancelBooking(bid);
                    break;

                case 7:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
