
package com.movieticket;

public class UpiPayment implements Payment {

    private String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public boolean pay(double amount) {
        if (upiId == null || !upiId.matches("[\\w.-]+@[\\w.-]+")) {
            System.out.println("Invalid UPI ID!");
            return false;
        }

        System.out.println("UPI payment successful!");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Amount: Rs." + amount);

        return true;
    }
}
