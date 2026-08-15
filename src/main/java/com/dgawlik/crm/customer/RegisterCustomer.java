package com.dgawlik.crm.customer;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

import com.dgawlik.crm.common.CrmException;
import com.dgawlik.crm.common.CrmInput;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements UC-001 / US-001. */
@Service
public class RegisterCustomer {

    private final CustomerRepository customerRepository;
    private final Clock clock;

    public RegisterCustomer(CustomerRepository customerRepository, Clock clock) {
        this.customerRepository = customerRepository;
        this.clock = clock;
    }

    @Transactional
    public Customer execute(Command command) {
        if (command == null) {
            throw CrmException.validation("request body is required.");
        }

        String name = CrmInput.requiredText(command.name(), "name", 200);
        String email = CrmInput.email(command.email());
        if (customerRepository.existsByEmailIgnoreCase(email)) {
            throw CrmException.customerEmailAlreadyExists();
        }

        Customer customer = new Customer(UUID.randomUUID(), true, name, email, CustomerStatus.ACTIVE, Instant.now(clock));
        try {
            return customerRepository.save(customer);
        } catch (DataIntegrityViolationException exception) {
            throw CrmException.customerEmailAlreadyExists();
        }
    }

    public record Command(String name, String email) {
    }
}

