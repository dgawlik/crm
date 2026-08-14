package com.dgawlik.crm.customer;

import java.util.UUID;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface CustomerRepository extends CrudRepository<Customer, UUID> {

    @Query("SELECT EXISTS(SELECT 1 FROM customers WHERE LOWER(email) = LOWER(:email))")
    boolean existsByEmailIgnoreCase(@Param("email") String email);
}

