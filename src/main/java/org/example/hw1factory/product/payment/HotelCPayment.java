package org.example.hw1factory.product.payment;

public class HotelCPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("HotelC Payment");
    }
}