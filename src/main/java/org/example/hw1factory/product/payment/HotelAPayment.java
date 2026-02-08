package org.example.hw1factory.product.payment;

public class HotelAPayment implements Payment {
    @Override
    public void pay() {
        System.out.println("HotelA Payment");
    }
}