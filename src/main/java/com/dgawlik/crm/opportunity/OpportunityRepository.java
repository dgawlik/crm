package com.dgawlik.crm.opportunity;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;

public interface OpportunityRepository extends CrudRepository<Opportunity, UUID> {
}

