package com.dgawlik.crm.opportunity;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("opportunities")
public record Opportunity(
        @Id UUID id,
        @Column("customer_id") UUID customerId,
        String name,
        @Column("expected_value") BigDecimal expectedValue,
        OpportunityStage stage,
        @Column("created_at") Instant createdAt) {
}


