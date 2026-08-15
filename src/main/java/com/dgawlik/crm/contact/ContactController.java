package com.dgawlik.crm.contact;

import java.net.URI;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** HTTP entry point for UC-002 / US-002. */
@RestController
@RequestMapping("/api/customers/{customerId}/contacts")
public class ContactController {

    private final AddCustomerContact addCustomerContact;

    public ContactController(AddCustomerContact addCustomerContact) {
        this.addCustomerContact = addCustomerContact;
    }

    @PostMapping
    public ResponseEntity<Contact> add(@PathVariable UUID customerId,
            @RequestBody AddCustomerContact.Command command) {
        Contact contact = addCustomerContact.execute(customerId, command);
        return ResponseEntity.created(URI.create("/api/customers/" + customerId + "/contacts/" + contact.id()))
                .body(contact);
    }
}

