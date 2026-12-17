package com.amazon.domain.entity.locker;

import java.util.Objects;
import java.util.UUID;

import com.amazon.domain.enums.locker.LockerStatus;
import com.amazon.shared.domain.entity.BaseEntity;
import com.amazon.shared.domain.entity.Coordinate;
import com.amazon.shared.infrastructure.Utility;

public class Locker extends BaseEntity {
    private UUID id;
    private String name;
    private int totalCompartments;
    private int availableCompartments;
    private Coordinate coordinate;
    private String address;
    private LockerStatus status = LockerStatus.AVAILABLE;

    Locker(String name, int totalCompartments, Coordinate coordinate, String address) {
        if (totalCompartments <= 0) {
            throw new IllegalArgumentException(
                    "Total compartments must be greater than zero.");
        }
        this.id = Utility.generateUuid();
        this.name = name;
        this.totalCompartments = totalCompartments;
        this.coordinate = Objects.requireNonNull(coordinate, "Coordinate cannot be null");
        this.address = Objects.requireNonNull(address, "Address cannot be null");
        this.availableCompartments = totalCompartments;
    }

    public void markAvailable() {
        this.status = LockerStatus.AVAILABLE;
    }

    public void markUnavailable() {
        this.status = LockerStatus.UNAVAILABLE;
    }

    public void markMaintenance() {
        this.status = LockerStatus.MAINTENANCE;
    }

    public boolean isAvailable() {
        return this.status == LockerStatus.AVAILABLE && this.availableCompartments > 0;
    }

    public void reserveCompartment() {
        if (!isAvailable()) {
            throw new IllegalStateException("Locker is unavailable.");
        }

        availableCompartments--;
    }

    public void releaseCompartment() {
        if (availableCompartments >= totalCompartments) {
            throw new IllegalStateException(
                    "All compartments are already available.");
        }

        availableCompartments++;
    }
}
