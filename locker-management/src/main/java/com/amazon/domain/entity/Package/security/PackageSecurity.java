package com.amazon.domain.entity.Package.security;

import java.time.Instant;
import java.util.UUID;

import com.amazon.shared.domain.entity.BaseEntity;

public abstract class PackageSecurity extends BaseEntity {

    private final UUID id;
    private final UUID packageId;

    private String passcodeHash;
    private Instant passcodeExpiresAt;

    protected PackageSecurity(UUID packageId) {
        this.id = UUID.randomUUID();
        this.packageId = packageId;
    }

    public void assignPasscode(String passcodeHash, Instant expiresAt) {

        if (passcodeHash == null || passcodeHash.isBlank()) {
            throw new IllegalArgumentException("Invalid passcode hash.");
        }

        if (expiresAt == null || !expiresAt.isAfter(Instant.now())) {
            throw new IllegalArgumentException("Invalid expiration time.");
        }

        if (passcodeExpiresAt != null &&
                Instant.now().isBefore(passcodeExpiresAt)) {
            throw new IllegalStateException(
                "An active passcode already exists."
            );
        }

        this.passcodeHash = passcodeHash;
        this.passcodeExpiresAt = expiresAt;
    }

    public boolean isPasscodeExpired() {
        return passcodeExpiresAt == null ||
                !Instant.now().isBefore(passcodeExpiresAt);
    }

    public boolean validatePasscode(String inputHash) {

        if (inputHash == null || passcodeHash == null ||
                isPasscodeExpired()) {
            return false;
        }

        return passcodeHash.equals(inputHash);
    }

    public UUID getPackageId() {
        return packageId;
    }
}