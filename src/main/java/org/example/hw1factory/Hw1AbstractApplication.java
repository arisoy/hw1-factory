package org.example.hw1factory;

import org.example.hw1factory.app.HotelApplication;
import org.example.hw1factory.factory.HotelAFactory;
import org.example.hw1factory.factory.HotelFactory;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Hw1AbstractApplication {

    public static void main(String[] args) {

        HotelFactory factory = new HotelAFactory();
        // HotelFactory factory = new HotelBFactory();
        // HotelFactory factory = new HotelCFactory();

        HotelApplication app = new HotelApplication(factory);
        app.run();
    }
}
