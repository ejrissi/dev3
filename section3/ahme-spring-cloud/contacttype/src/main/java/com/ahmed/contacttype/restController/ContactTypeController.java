package com.ahmed.contacttype.restController;

import com.ahmed.contacttype.dto.APIResponseDto;
import com.ahmed.contacttype.dto.ContactTypeDto;
import com.ahmed.contacttype.service.ContactTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/contactTypes")
@AllArgsConstructor
public class ContactTypeController {

    private ContactTypeService contactTypeService;

    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getContactTypeById(@PathVariable("id") Long id) 
    {
        return new ResponseEntity<APIResponseDto>(
                contactTypeService.getContactTypeById(id),
                HttpStatus.OK
        );
    }

}
