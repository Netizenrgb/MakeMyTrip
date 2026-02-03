package com.makemytrip.makemytrip.models;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Document(collection = "hotel_rooms")
public class HotelRoom {

    @Id
    private String id;

    private String hotelId;

    private String roomType;     // STANDARD / DELUXE / SUITE
    private double price;

    private int availableCount; // number of rooms available

    private boolean available;  // quick UI flag

    private String preview3dUrl; // 3D room preview link
}
