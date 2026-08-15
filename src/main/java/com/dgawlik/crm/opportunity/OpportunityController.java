package com.dgawlik.crm.opportunity;

import java.net.URI;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** HTTP entry point for UC-003 / US-003. */
@RestController
@RequestMapping("/api/customers/{customerId}/opportunities")
public class OpportunityController {

    private final CreateSalesOpportunity createSalesOpportunity;

    public OpportunityController(CreateSalesOpportunity createSalesOpportunity) {
        this.createSalesOpportunity = createSalesOpportunity;
    }

    @PostMapping
    public ResponseEntity<Opportunity> create(@PathVariable UUID customerId,
            @RequestBody CreateSalesOpportunity.Command command) {
        Opportunity opportunity = createSalesOpportunity.execute(customerId, command);
        return ResponseEntity.created(
                URI.create("/api/customers/" + customerId + "/opportunities/" + opportunity.id())).body(opportunity);
    }
}

