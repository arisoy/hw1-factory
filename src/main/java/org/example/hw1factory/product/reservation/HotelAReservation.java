package org.example.hw1factory.product.reservation;

public class HotelAReservation implements Reservation {
    @Override
    public void reserve() {
        System.out.println("HotelA Reservation");
    }
}
