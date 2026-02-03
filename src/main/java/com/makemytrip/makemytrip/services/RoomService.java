package com.makemytrip.makemytrip.services;

import com.makemytrip.makemytrip.models.HotelRoom;
import com.makemytrip.makemytrip.models.UserPreference;
import com.makemytrip.makemytrip.repositories.HotelRoomRepository;
import com.makemytrip.makemytrip.repositories.UserPreferenceRepository;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class RoomService {

    @Autowired
    private HotelRoomRepository roomRepo;

    @Autowired
    private UserPreferenceRepository prefRepo;

    public List<HotelRoom> getRooms(String hotelId) {
        return roomRepo.findByHotelId(hotelId);
    }

    public HotelRoom selectRoom(String roomId, String userId) {

        HotelRoom room = roomRepo.findById(roomId)
                .orElseThrow(() -> new RuntimeException("Room not found"));

        if (room.getAvailableCount() <= 0) {
            throw new RuntimeException("No rooms available");
        }

        room.setAvailableCount(room.getAvailableCount() - 1);
        roomRepo.save(room);

        saveRoomPreference(userId, room.getRoomType());
        return room;
    }

    private void saveRoomPreference(String userId, String roomType) {
        UserPreference pref = prefRepo
                .findByUserId(userId)
                .orElse(new UserPreference());

        pref.setUserId(userId);
        pref.setPreferredRoomType(roomType);

        prefRepo.save(pref);
    }

    public List<HotelRoom> seedRooms(String hotelId) {
        List<HotelRoom> rooms = List.of(
                createRoom(hotelId, "STANDARD", 2500),
                createRoom(hotelId, "DELUXE", 3500),
                createRoom(hotelId, "SUITE", 5500)
        );
        return roomRepo.saveAll(rooms);
    }

    private HotelRoom createRoom(String hotelId, String type, double price) {
        HotelRoom room = new HotelRoom();
        room.setHotelId(hotelId);
        room.setRoomType(type);
        room.setPrice(price);
        room.setAvailable(true);
        room.setPreview3dUrl("https://cdn.rooms/" + type + ".glb");
        return room;
    }


}
