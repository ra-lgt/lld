package com.amazon.domain.entity.Package.security;

import java.util.Date;
import java.util.Objects;
import java.util.UUID;

import com.amazon.domain.enums.user.Users;

public class PackageLockAttempt {
    private UUID id;
    private UUID lockerId;
    private UUID compartmentId;
    private UUID packageId;
    private Date attemptTime;
    private Users userType;
    private boolean isSuccessful = false;
    private String message;

    public PackageLockAttempt(UUID lockerId, UUID compartmentId, UUID packageId, Users userType, boolean isSuccessful,
            String message) {
        this.id = UUID.randomUUID();
        this.lockerId = Objects.requireNonNull(lockerId, "Locker ID cannot be null.");
        this.compartmentId = Objects.requireNonNull(compartmentId, "Compartment ID cannot be null.");
        this.packageId = Objects.requireNonNull(packageId, "Package ID cannot be null.");
        this.attemptTime = new Date();
        this.userType = Objects.requireNonNull(userType, "User type cannot be null.");
        this.isSuccessful = isSuccessful;
        this.message = message;
    }
}