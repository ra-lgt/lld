package com.amazon.shared.domain.entity;

public class Coordinate {

    private final double latitude;
    private final double longitude;

    public Coordinate(double latitude, double longitude) {

        if (latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Invalid latitude.");
        }

        if (longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Invalid longitude.");
        }

        this.latitude = latitude;
        this.longitude = longitude;
    }
}
