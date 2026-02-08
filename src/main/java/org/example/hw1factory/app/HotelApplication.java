package org.example.hw1factory.app;

import org.example.hw1factory.factory.HotelFactory;
import org.example.hw1factory.product.customer.Customer;
import org.example.hw1factory.product.payment.Payment;
import org.example.hw1factory.product.reservation.Reservation;
import org.example.hw1factory.product.room.Room;

public class HotelApplication {

    private final Customer customer;
    private final Room room;
    private final Reservation reservation;
    private final Payment payment;

    public HotelApplication(HotelFactory factory) {
        this.customer = factory.createCustomer();
        this.room = factory.createRoom();
        this.reservation = factory.createReservation();
        this.payment = factory.createPayment();
    }

    public void run() {
        customer.info();
        room.info();
        reservation.reserve();
        payment.pay();
    }
}
