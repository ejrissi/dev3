package com.ahmed.contacttype.service;

import com.ahmed.contacttype.dto.APIResponseDto;
import com.ahmed.contacttype.dto.ContactTypeDto;

public interface ContactTypeService {

    APIResponseDto getContactTypeById(Long id);

}
