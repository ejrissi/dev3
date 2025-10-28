package com.ahmed.contacttype.service;

import org.springframework.stereotype.Service;

import com.ahmed.contacttype.dto.ContactTypeDto;
import com.ahmed.contacttype.entities.ContactType;
import com.ahmed.contacttype.repos.ContactTypeRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class ContactTypeServiceImpl implements ContactTypeService {

    private final ContactTypeRepository contactTypeRepository;

    @Override
    public ContactTypeDto getContactTypeById(Long id) {
        ContactType contactType = contactTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ContactType not found with id: " + id));

        return new ContactTypeDto(
                contactType.getId(),
                contactType.getContactName()

        );
    }
}
