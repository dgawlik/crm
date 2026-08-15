package com.dgawlik.crm.customer;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** HTTP entry point for UC-001 / US-001. */
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final RegisterCustomer registerCustomer;

    public CustomerController(RegisterCustomer registerCustomer) {
        this.registerCustomer = registerCustomer;
    }

    @PostMapping
    public ResponseEntity<Customer> register(@RequestBody RegisterCustomer.Command command) {
        Customer customer = registerCustomer.execute(command);
        return ResponseEntity.created(URI.create("/api/customers/" + customer.id)).body(customer);
    }
}

