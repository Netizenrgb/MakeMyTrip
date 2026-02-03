package com.makemytrip.makemytrip.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "user_preferences")
public class UserPreference {

    @Id
    private String id;

    private String userId;

    // ✈️ FLIGHT PREFS
    private String preferredDestination;
    private String preferredSeatType;

    // 🏨 HOTEL PREFS
    private String preferredRoomType;

    // 🧠 RECOMMENDATION FEEDBACK
    private String avoidedItemId;

    // 💰 PRICE FREEZE
    private LocalDateTime priceFreezeUntil;

    // ---------------- GETTERS / SETTERS ----------------

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPreferredDestination() {
        return preferredDestination;
    }

    public void setPreferredDestination(String preferredDestination) {
        this.preferredDestination = preferredDestination;
    }

    public String getPreferredSeatType() {
        return preferredSeatType;
    }

    public void setPreferredSeatType(String preferredSeatType) {
        this.preferredSeatType = preferredSeatType;
    }

    public String getPreferredRoomType() {
        return preferredRoomType;
    }

    public void setPreferredRoomType(String preferredRoomType) {
        this.preferredRoomType = preferredRoomType;
    }

    public String getAvoidedItemId() {
        return avoidedItemId;
    }

    public void setAvoidedItemId(String avoidedItemId) {
        this.avoidedItemId = avoidedItemId;
    }

    public LocalDateTime getPriceFreezeUntil() {
        return priceFreezeUntil;
    }

    public void setPriceFreezeUntil(LocalDateTime priceFreezeUntil) {
        this.priceFreezeUntil = priceFreezeUntil;
    }
}
