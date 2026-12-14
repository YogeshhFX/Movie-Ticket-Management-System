
package com.movieticket;

public class CashPayment implements Payment {

    @Override
    public boolean pay(double amount) {
        System.out.println("Cash payment successful!");
        System.out.println("Amount: Rs." + amount);
        return true;
    }
}
