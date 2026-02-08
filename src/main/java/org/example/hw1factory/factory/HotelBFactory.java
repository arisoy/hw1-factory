package org.example.hw1factory.factory;

import org.example.hw1factory.product.customer.Customer;
import org.example.hw1factory.product.customer.HotelBCustomer;
import org.example.hw1factory.product.payment.HotelBPayment;
import org.example.hw1factory.product.payment.Payment;
import org.example.hw1factory.product.reservation.HotelBReservation;
import org.example.hw1factory.product.reservation.Reservation;
import org.example.hw1factory.product.room.HotelBRoom;
import org.example.hw1factory.product.room.Room;

public class HotelBFactory implements HotelFactory {

    public Customer createCustomer() {
        return new HotelBCustomer();
    }

    public Room createRoom() {
        return new HotelBRoom();
    }

    public Reservation createReservation() {
        return new HotelBReservation();
    }

    public Payment createPayment() {
        return new HotelBPayment();
    }
}
