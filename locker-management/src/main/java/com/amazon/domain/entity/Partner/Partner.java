package com.amazon.domain.entity.Partner;

import java.util.UUID;

import com.amazon.domain.enums.partner.PartnerAvailability;
import com.amazon.domain.enums.partner.PartnerStatus;
import com.amazon.shared.domain.entity.BaseEntity;

public class Partner extends BaseEntity {

    private UUID id;
    private String name;
    private String email;
    private PartnerStatus status;
    private PartnerAvailability availability;
    private String address;

    public boolean isActive() {
        return status == PartnerStatus.ACTIVE;
    }

    public boolean isAvailable() {
        return availability == PartnerAvailability.AVAILABLE;
    }

    public void markAvailable() {
        this.availability = PartnerAvailability.AVAILABLE;
    }

    public void markUnavailable() {
        this.availability = PartnerAvailability.NOT_AVAILABLE;
    }
}