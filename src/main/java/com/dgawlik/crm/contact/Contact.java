package com.dgawlik.crm.contact;

import java.time.Instant;
import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("contacts")
public record Contact(
        @Id UUID id,
        @Column("customer_id") UUID customerId,
        @Column("first_name") String firstName,
        @Column("last_name") String lastName,
        String email,
        @Column("created_at") Instant createdAt) {
}


