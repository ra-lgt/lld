package com.amazon.domain.entity.Partner;

import java.time.Instant;
import java.util.Date;
import java.util.UUID;

import com.amazon.shared.domain.entity.Coordinate;

public class PartnerGPS {
    private UUID partnerId;
    private Coordinate coordinate;
    private Instant lastUpdated=new Date().toInstant();
}
