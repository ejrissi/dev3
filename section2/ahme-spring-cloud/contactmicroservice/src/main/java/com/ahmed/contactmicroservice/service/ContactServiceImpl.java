package com.ahmed.contactmicroservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ahmed.contactmicroservice.dto.ContactDto;
import com.ahmed.contactmicroservice.entities.Contact;
import com.ahmed.contactmicroservice.repo.ContactRepo;

@Service

public class ContactServiceImpl  implements  ContactService{

    @Autowired
    ContactRepo contactRepo;

    
    @Override
    public ContactDto getContactByEmailContact(String email) {
        Contact dep = contactRepo.findByEmailContact(email);
        ContactDto contactDto = new ContactDto(
            dep.getIdContact(),
                dep.getName(),
                dep.getEmailContact(),
                dep.getDateCreation()
        );

        return contactDto;
    }

}
