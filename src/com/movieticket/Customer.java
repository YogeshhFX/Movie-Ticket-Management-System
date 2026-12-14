
package com.movieticket;

public class Customer extends Person {

    private int customerId;

    public Customer(int customerId, String name, String phone) {
        super(name, phone);
        this.customerId = customerId;
    }

    @Override
    public void displayDetails() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + getName());
        System.out.println("Phone: " + getPhone());
    }
}
