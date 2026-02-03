package com.makemytrip.makemytrip.models;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@Document(collection = "price_history")
public class PriceHistory {

    @Id
    private String id;

    private String entityType; // FLIGHT / ROOM
    private String entityId;

    private double oldPrice;
    private double newPrice;

    private String reason; // HOLIDAY / HIGH_DEMAND
    private LocalDateTime changedAt;
}
