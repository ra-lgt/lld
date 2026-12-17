package com.amazon.domain.entity.Package;

import java.util.Date;
import java.util.Objects;
import java.util.UUID;

public class PackageShip {
    private UUID id;
    private UUID packageId;
    private UUID orderId;
    private UUID partnerId;
    private Date shippedAt;

    public PackageShip(UUID packageId, UUID orderId, UUID partnerId) {
        this.id = UUID.randomUUID();
        this.packageId = Objects.requireNonNull(packageId, "Package ID cannot be null.");
        this.orderId = Objects.requireNonNull(orderId, "Order ID cannot be null.");
        this.partnerId = Objects.requireNonNull(partnerId, "Partner ID cannot be null.");
        this.shippedAt = new Date();
    }
}
