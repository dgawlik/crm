package com.dgawlik.crm.contact;

import java.util.UUID;

import org.springframework.data.repository.CrudRepository;

public interface ContactRepository extends CrudRepository<Contact, UUID> {
}

