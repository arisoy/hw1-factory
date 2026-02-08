package org.example.hw1factory.factory;

import org.example.hw1factory.product.customer.Customer;
import org.example.hw1factory.product.customer.HotelACustomer;
import org.example.hw1factory.product.payment.HotelAPayment;
import org.example.hw1factory.product.payment.Payment;
import org.example.hw1factory.product.reservation.HotelAReservation;
import org.example.hw1factory.product.reservation.Reservation;
import org.example.hw1factory.product.room.HotelARoom;
import org.example.hw1factory.product.room.Room;

public class HotelAFactory implements HotelFactory {

    public Customer createCustomer() {
        return new HotelACustomer();
    }

    public Room createRoom() {
        return new HotelARoom();
    }

    public Reservation createReservation() {
        return new HotelAReservation();
    }

    public Payment createPayment() {
        return new HotelAPayment();
    }
}
