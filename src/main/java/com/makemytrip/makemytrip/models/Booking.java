package com.makemytrip.makemytrip.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "bookings")
public class Booking {

    @Id
    private String id;

    private String userId;
    private String serviceType; // FLIGHT / HOTEL
    private String serviceId;   // flightId / hotelId

    private double amountPaid;
    private LocalDateTime bookingTime;

    // Cancellation
    private boolean cancelled = false;
    private String cancellationReason;
    private double refundAmount;
    private String refundStatus;
    private LocalDateTime cancelledAt;

    // getters & setters
    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getServiceType() { return serviceType; }
    public String getServiceId() { return serviceId; }
    public double getAmountPaid() { return amountPaid; }
    public LocalDateTime getBookingTime() { return bookingTime; }

    public void setId(String id) { this.id = id; }
    public void setUserId(String userId) { this.userId = userId; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public void setServiceId(String serviceId) { this.serviceId = serviceId; }
    public void setAmountPaid(double amountPaid) { this.amountPaid = amountPaid; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }

    public boolean isCancelled() { return cancelled; }
    public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }

    public String getCancellationReason() { return cancellationReason; }
    public void setCancellationReason(String cancellationReason) {
        this.cancellationReason = cancellationReason;
    }

    public double getRefundAmount() { return refundAmount; }
    public void setRefundAmount(double refundAmount) { this.refundAmount = refundAmount; }

    public String getRefundStatus() { return refundStatus; }
    public void setRefundStatus(String refundStatus) { this.refundStatus = refundStatus; }

    public LocalDateTime getCancelledAt() { return cancelledAt; }
    public void setCancelledAt(LocalDateTime cancelledAt) {
        this.cancelledAt = cancelledAt;
    }
}
