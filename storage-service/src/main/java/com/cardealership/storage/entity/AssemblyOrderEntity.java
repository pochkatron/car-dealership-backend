package com.cardealership.storage.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import com.cardealership.storage.domain.AssemblyOrderStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "assembly_orders")
public class AssemblyOrderEntity extends BaseEntity {

    @Column(name = "source_order_id", nullable = false)
    private UUID sourceOrderId;

    @Column(name = "source_order_type", nullable = false)
    private String sourceOrderType;

    @Column(name = "car_id")
    private UUID carId;

    @Column(name = "car_model_id")
    private UUID carModelId;

    @Column(name = "responsible_warehouse_user_id")
    private UUID responsibleWarehouseUserId;

    @Column(name = "trace_id")
    private String traceId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AssemblyOrderStatus status;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "assembly_order_required_parts",
            joinColumns = @JoinColumn(name = "assembly_order_id")
    )
    private List<AssemblyOrderRequiredPartEntity> requiredParts = new ArrayList<>();

    public UUID getSourceOrderId() {
        return sourceOrderId;
    }

    public void setSourceOrderId(UUID sourceOrderId) {
        this.sourceOrderId = sourceOrderId;
    }

    public String getSourceOrderType() {
        return sourceOrderType;
    }

    public void setSourceOrderType(String sourceOrderType) {
        this.sourceOrderType = sourceOrderType;
    }

    public UUID getCarId() {
        return carId;
    }

    public void setCarId(UUID carId) {
        this.carId = carId;
    }

    public UUID getCarModelId() {
        return carModelId;
    }

    public void setCarModelId(UUID carModelId) {
        this.carModelId = carModelId;
    }

    public UUID getResponsibleWarehouseUserId() {
        return responsibleWarehouseUserId;
    }

    public void setResponsibleWarehouseUserId(UUID responsibleWarehouseUserId) {
        this.responsibleWarehouseUserId = responsibleWarehouseUserId;
    }

    public String getTraceId() {
        return traceId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }

    public AssemblyOrderStatus getStatus() {
        return status;
    }

    public void setStatus(AssemblyOrderStatus status) {
        this.status = status;
    }

    public List<AssemblyOrderRequiredPartEntity> getRequiredParts() {
        return requiredParts;
    }

    public void setRequiredParts(List<AssemblyOrderRequiredPartEntity> requiredParts) {
        this.requiredParts = requiredParts;
    }
}
