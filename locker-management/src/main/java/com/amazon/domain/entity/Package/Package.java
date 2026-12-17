package com.amazon.domain.entity.Package;

import java.util.List;
import java.util.UUID;

import com.amazon.domain.enums.packages.PackageStatus;
import com.amazon.domain.exceptions.PackageBuilderException;
import com.amazon.shared.domain.entity.BaseEntity;
import com.amazon.shared.domain.entity.Coordinate;
import com.amazon.shared.domain.enums.Size;
import com.amazon.shared.infrastructure.Utility;

public class Package extends BaseEntity {
    private final UUID id;
    private final UUID orderId;
    private UUID lockerId;
    private UUID compartmentId;
    private String displayName;
    private List<PackageItem> packageItems;
    private PackageStatus status;
    private Size packageSize;
    private String comment;
    private String qrCodePath;
    private Coordinate packageCoordinate;

    public void markAsShipped() {
        if (this.status != PackageStatus.CREATED) {
            throw new PackageBuilderException("Only created packages can be marked as shipped.");
        }
        this.status = PackageStatus.SHIPPED;
    }

    public void markAsCollected() {
        if (this.status != PackageStatus.SHIPPED) {
            throw new PackageBuilderException("Only shipped packages can be marked as collected.");
        }
        this.status = PackageStatus.COLLECTED;
    }

    public void markAsCancelled() {
        if (this.status != PackageStatus.CREATED) {
            throw new PackageBuilderException("Only created packages can be marked as cancelled.");
        }
        this.status = PackageStatus.CANCELLED;
    }

    private Package(PackageBuilder packageBuilder) {
        this.id = packageBuilder.id;
        this.orderId = packageBuilder.orderId;
        this.lockerId = packageBuilder.lockerId;
        this.compartmentId = packageBuilder.compartmentId;
        this.displayName = packageBuilder.displayName;
        this.packageItems = packageBuilder.packageItems;
        this.status = packageBuilder.status;
        this.packageSize = packageBuilder.packageSize;
        this.comment = packageBuilder.comment;
        this.qrCodePath = packageBuilder.qrCodePath;
        this.packageCoordinate = packageBuilder.packageCoordinate;

    }

    public static class PackageBuilder extends BaseEntity {
        private UUID id;
        private UUID orderId;
        private UUID lockerId;
        private UUID compartmentId;
        private String displayName;
        private List<PackageItem> packageItems;
        private PackageStatus status;
        private Size packageSize;
        private String comment;
        private String qrCodePath;
        private Coordinate packageCoordinate;

        public PackageBuilder(UUID orderId) {
            this.orderId = orderId;
        }

        public PackageBuilder lockerId(UUID lockerId) {
            this.lockerId = lockerId;
            return this;
        }

        public PackageBuilder compartmentId(UUID compartmentId) {
            this.compartmentId = compartmentId;
            return this;
        }

        public PackageBuilder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        public PackageBuilder packageItems(List<PackageItem> packageItems) {
            this.packageItems = packageItems;
            return this;
        }

        public PackageBuilder status(PackageStatus status) {
            this.status = status;
            return this;
        }

        public PackageBuilder packageSize(Size packageSize) {
            this.packageSize = packageSize;
            return this;
        }

        public PackageBuilder comment(String comment) {
            this.comment = comment;
            return this;
        }

        public PackageBuilder qrCodePath(String qrCodePath) {
            this.qrCodePath = qrCodePath;
            return this;
        }

        public PackageBuilder packageCoordinate(Coordinate packageCoordinate) {
            this.packageCoordinate = packageCoordinate;
            return this;
        }

        public Package build() {
            this.id = Utility.generateUuid();
            this.status = PackageStatus.CREATED;
            this.updatedAt = Utility.getCurrentTimestamp();
            this.displayName = this.displayName != null ? this.displayName : "Package " + this.id.toString();
            if (this.createdAt == null) {
                this.createdAt = Utility.getCurrentTimestamp();
            }
            if (this.orderId==null || this.lockerId == null || this.compartmentId == null
                    || this.packageItems.size() == 0) {
                throw new PackageBuilderException(
                        "Order ID, Locker ID, Compartment ID, and Package Items are required fields.");
            }
            return new Package(this);
        }
    }
}