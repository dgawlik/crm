package com.dgawlik.crm.contact;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

import com.dgawlik.crm.common.CrmException;
import com.dgawlik.crm.common.CrmInput;
import com.dgawlik.crm.customer.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Implements UC-002 / US-002. */
@Service
public class AddCustomerContact {

    private final CustomerRepository customerRepository;
    private final ContactRepository contactRepository;
    private final Clock clock;

    public AddCustomerContact(CustomerRepository customerRepository, ContactRepository contactRepository, Clock clock) {
        this.customerRepository = customerRepository;
        this.contactRepository = contactRepository;
        this.clock = clock;
    }

    @Transactional
    public Contact execute(UUID customerId, Command command) {
        if (customerId == null) {
            throw CrmException.validation("customerId is required.");
        }
        if (command == null) {
            throw CrmException.validation("request body is required.");
        }

        String firstName = CrmInput.requiredText(command.firstName(), "firstName", 100);
        String lastName = CrmInput.requiredText(command.lastName(), "lastName", 100);
        String email = CrmInput.email(command.email());
        if (!customerRepository.existsById(customerId)) {
            throw CrmException.customerNotFound();
        }

        return contactRepository.save(new Contact(UUID.randomUUID(), customerId, firstName, lastName, email, Instant.now(clock)));
    }

    public record Command(String firstName, String lastName, String email) {
    }
}

