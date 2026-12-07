package com.cardealership.storage.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.util.UUID;

@Embeddable
public class AssemblyOrderRequiredPartEntity {

    @Column(name = "part_id")
    private UUID partId;

    @Column(name = "stable_part_id", nullable = false)
    private UUID stablePartId;

    @Column(nullable = false)
    private int quantity;

    public UUID getPartId() {
        return partId;
    }

    public void setPartId(UUID partId) {
        this.partId = partId;
    }

    public UUID getStablePartId() {
        return stablePartId;
    }

    public void setStablePartId(UUID stablePartId) {
        this.stablePartId = stablePartId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
