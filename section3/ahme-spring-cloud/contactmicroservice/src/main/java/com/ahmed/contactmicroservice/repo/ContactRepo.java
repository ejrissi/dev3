package com.ahmed.contactmicroservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ahmed.contactmicroservice.entities.Contact;

public interface ContactRepo extends JpaRepository<Contact, Long> {

    Contact findByEmailContact(String emailContact);

}
