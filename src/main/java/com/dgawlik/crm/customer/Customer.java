package com.dgawlik.crm.customer;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.Instant;
import java.util.UUID;

@Table("customers")
public class Customer implements Persistable<UUID> {
    @Id
    public UUID id;
    @Transient
    public boolean isNew;
    public String name;
    public String email;
    public CustomerStatus status;
    @Column("created_at")
    public Instant createdAt;

    public Customer(UUID id, boolean isNew, String name, String email, CustomerStatus status, Instant createdAt) {
        this.id = id;
        this.isNew = isNew;
        this.name = name;
        this.email = email;
        this.status = status;
        this.createdAt = createdAt;
    }

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public boolean isNew() {
        return isNew;
    }
}


