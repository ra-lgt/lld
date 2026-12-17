package com.amazon.domain.entity.compartment;

import java.util.UUID;

import com.amazon.domain.enums.compartment.CompartmentStatus;
import com.amazon.shared.domain.entity.BaseEntity;
import com.amazon.shared.domain.enums.Size;
import com.amazon.shared.infrastructure.Utility;

public class Compartment extends BaseEntity {
    private UUID id;
    private String code;
    private UUID lockerId;
    private CompartmentStatus status;
    private Size size;

    Compartment(UUID lockerId, String code, Size size) {
        this.id = Utility.generateUuid();
        this.lockerId = lockerId;
        this.code = code;
        this.size = size;
        this.status = CompartmentStatus.AVAILABLE;
    }

    public void markAvailable() {
        this.status = CompartmentStatus.AVAILABLE;
    }
    public void markOccupied() {
        this.status = CompartmentStatus.BOOKED;
    }
    public void markItemDeposited() {
        this.status = CompartmentStatus.ITEM_DEPOSITED;
    }
    public void markItemPickedUp() {
        this.status = CompartmentStatus.ITEM_PICKED_UP;
    }
    public void markUnavailable() {
        this.status = CompartmentStatus.UNAVAILABLE;
    }
    public void markMaintenance() {
        this.status = CompartmentStatus.MAINTENANCE;
    }
    public void markExpired() {
        this.status = CompartmentStatus.EXPIRED;
    }
    public boolean isAvailable(Size packageSize) {
        return this.status == CompartmentStatus.AVAILABLE && this.size == packageSize;
    }
}
