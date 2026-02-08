package org.example.hw1factory.factory;

import org.example.hw1factory.product.customer.Customer;
import org.example.hw1factory.product.customer.HotelCCustomer;
import org.example.hw1factory.product.payment.HotelCPayment;
import org.example.hw1factory.product.payment.Payment;
import org.example.hw1factory.product.reservation.HotelCReservation;
import org.example.hw1factory.product.reservation.Reservation;
import org.example.hw1factory.product.room.HotelCRoom;
import org.example.hw1factory.product.room.Room;

public class HotelCFactory implements HotelFactory {

    public Customer createCustomer() {
        return new HotelCCustomer();
    }

    public Room createRoom() {
        return new HotelCRoom();
    }

    public Reservation createReservation() {
        return new HotelCReservation();
    }

    public Payment createPayment() {
        return new HotelCPayment();
    }
}
