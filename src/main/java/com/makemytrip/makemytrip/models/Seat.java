package com.makemytrip.makemytrip.models;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "seats")
public class Seat {

    @Id
    private String id;

    private String flightId;
    private String seatNumber;
    private String seatType; // STANDARD / PREMIUM
    private double price;
    private boolean booked;

    // getters & setters
}
