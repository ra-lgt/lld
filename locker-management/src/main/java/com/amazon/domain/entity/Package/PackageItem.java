package com.amazon.domain.entity.Package;

import java.util.UUID;

public class PackageItem {

    private UUID id;
    private String name;
    private int quantity;
    private Double price;

    public PackageItem(UUID id, String name,
                       int quantity, Double price) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be positive."
            );
        }

        if (price == null || price < 0) {
            throw new IllegalArgumentException(
                "Price cannot be negative."
            );
        }

        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
}
