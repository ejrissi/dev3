package com.ahmed.contacttype.service;

import com.ahmed.contacttype.dto.ContactDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(url = "http://localhost:8080", value = "CONTACT")
public interface APIClient {

    @GetMapping("/api/contacts/{email}")
    ContactDto getContactByEmailContact(@PathVariable("email") String email);

}
