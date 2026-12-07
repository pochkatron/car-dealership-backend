package com.cardealership.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import com.cardealership.domain.order.CustomCarOrderStatus;

@Entity
@Table(name = "custom_car_orders")
public class CustomCarOrderEntity extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private UserEntity client;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "manager_id", nullable = false)
    private UserEntity manager;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "configuration_id", nullable = false)
    private BaseConfigurationEntity configuration;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CustomCarOrderStatus status;

    public UserEntity getClient() {
        return client;
    }

    public void setClient(UserEntity client) {
        this.client = client;
    }

    public UserEntity getManager() {
        return manager;
    }

    public void setManager(UserEntity manager) {
        this.manager = manager;
    }

    public BaseConfigurationEntity getConfiguration() {
        return configuration;
    }

    public void setConfiguration(BaseConfigurationEntity configuration) {
        this.configuration = configuration;
    }

    public CustomCarOrderStatus getStatus() {
        return status;
    }

    public void setStatus(CustomCarOrderStatus status) {
        this.status = status;
    }
}