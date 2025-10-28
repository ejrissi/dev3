package com.ahmed.contactmicroservice.restController;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ahmed.contactmicroservice.dto.ContactDto;
import com.ahmed.contactmicroservice.service.ContactService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/contacts")
@AllArgsConstructor
public class ContactController {
 private ContactService contactService;

 @GetMapping("{email}")
 public ResponseEntity<ContactDto> getContactByEmail(@PathVariable("email") String email)
 {
   return new ResponseEntity<ContactDto>(
     contactService.getContactByEmailContact(email),
     HttpStatus.OK
   );
 }
}
