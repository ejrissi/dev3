package com.ahmed.contactmicroservice.dto;

import java.util.Date;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor



public class ContactDto {

    private Long idContact;
    private String name;
    private Date dateCreation;
    private String emailContact;

    
    public ContactDto(Long idContact, String name, String emailContact, Date dateCreation) {
        this.idContact = idContact;
        this.name = name;
        this.dateCreation = dateCreation;
        this.emailContact = emailContact;
    }

    

}
