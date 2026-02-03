package com.makemytrip.makemytrip.repositories;

import com.makemytrip.makemytrip.models.HotelRoom;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface HotelRoomRepository
        extends MongoRepository<HotelRoom, String> {

    List<HotelRoom> findByHotelId(String hotelId);
}
