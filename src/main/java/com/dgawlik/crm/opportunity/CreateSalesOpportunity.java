package com.dgawlik.crm.opportunity;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

import com.dgawlik.crm.common.CrmException;
import com.dgawlik.crm.common.CrmInput;
import com.dgawlik.crm.customer.Customer;
import com.dgawlik.crm.customer.CustomerRepository;
import com.dgawlik.crm.customer.CustomerStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements UC-003 / US-003. */
@Service
public class CreateSalesOpportunity {

    private final CustomerRepository customerRepository;
    private final OpportunityRepository opportunityRepository;
    private final Clock clock;

    public CreateSalesOpportunity(CustomerRepository customerRepository, OpportunityRepository opportunityRepository,
                                  Clock clock) {
        this.customerRepository = customerRepository;
        this.opportunityRepository = opportunityRepository;
        this.clock = clock;
    }

    @Transactional
    public Opportunity execute(UUID customerId, Command command) {
        if (customerId == null) {
            throw CrmException.validation("customerId is required.");
        }
        if (command == null) {
            throw CrmException.validation("request body is required.");
        }

        String name = CrmInput.requiredText(command.name(), "name", 200);
        BigDecimal expectedValue = CrmInput.positiveAmount(command.expectedValue(), "expectedValue");
        Customer customer = customerRepository.findById(customerId).orElseThrow(CrmException::customerNotFound);
        if (customer.status != CustomerStatus.ACTIVE) {
            throw CrmException.customerIsInactive();
        }

        return opportunityRepository.save(new Opportunity(UUID.randomUUID(), customerId, name, expectedValue,
                OpportunityStage.LEAD, Instant.now(clock)));
    }

    public record Command(String name, BigDecimal expectedValue) {
    }
}

