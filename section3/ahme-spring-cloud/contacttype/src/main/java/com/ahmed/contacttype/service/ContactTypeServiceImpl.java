package com.ahmed.contacttype.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.ahmed.contacttype.dto.APIResponseDto;
import com.ahmed.contacttype.dto.ContactDto;
import com.ahmed.contacttype.dto.ContactTypeDto;
import com.ahmed.contacttype.entities.ContactType;
import com.ahmed.contacttype.repos.ContactTypeRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class ContactTypeServiceImpl implements ContactTypeService {
 
    @Autowired
     ContactTypeRepository contactTypeRepository;


    private APIClient apiClient;
    
    private WebClient webClient;
    // @Override
    // public ContactTypeDto getContactTypeById(Long id) {
    //     ContactType contactType = contactTypeRepository.findById(id)
    //             .orElseThrow(() -> new RuntimeException("ContactType not found with id: " + id));

    //     return new ContactTypeDto(
    //             contactType.getId(),
    //             contactType.getContactName(),
    //             contactType.getContactEmail()

    //     );
    // }

    @Override
    public APIResponseDto getContactTypeById(Long id) {

        ContactType contactType = contactTypeRepository.findById(id).get();
              
         
        // Fetch the Contact info via WebClient using the contactEmail
        // ContactDto contactDto = webClient.get()
        //         .uri("http://localhost:8080/api/contacts/" + contactType.getContactEmail())
        //         .retrieve()
        //         .bodyToMono(ContactDto.class)
        //         .block();

        ContactDto contactDto = apiClient.getContactByEmailContact(contactType.getContactEmail());
        ContactTypeDto contactTypeDto = new ContactTypeDto(
                contactType.getId(),
                contactType.getContactName(),
                contactType.getContactEmail()

        );

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setContactTypeDto(contactTypeDto);
        apiResponseDto.setContactDto(contactDto);

        return apiResponseDto;
    }
}
