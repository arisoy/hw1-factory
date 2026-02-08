package org.example.hw1factory.factory;

import org.example.hw1factory.product.customer.Customer;
import org.example.hw1factory.product.payment.Payment;
import org.example.hw1factory.product.reservation.Reservation;
import org.example.hw1factory.product.room.Room;

public interface HotelFactory {
    Customer createCustomer();
    Room createRoom();
    Reservation createReservation();
    Payment createPayment();
}