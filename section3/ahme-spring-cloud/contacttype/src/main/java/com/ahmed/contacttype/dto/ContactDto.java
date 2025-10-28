package com.ahmed.contacttype.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactDto {

    private Long idContact;
    private String name;
    private Date dateCreation;
    private String emailContact;

    
}
