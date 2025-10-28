package com.ahmed.contacttype.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ahmed.contacttype.entities.ContactType;

public interface ContactTypeRepository extends JpaRepository<ContactType, Long> {
}
