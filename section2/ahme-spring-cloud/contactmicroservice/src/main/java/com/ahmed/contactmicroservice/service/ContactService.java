package com.ahmed.contactmicroservice.service;

import com.ahmed.contactmicroservice.dto.ContactDto;

public interface ContactService {

    ContactDto getContactByEmailContact(String email);
}
