package org.example.hw1factory.product.payment;

public class HotelBPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("HotelB Payment");
    }
}