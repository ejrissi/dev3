package com.ahmed.contacttype.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class APIResponseDto {

    private ContactTypeDto contactTypeDto;
    private ContactDto contactDto;
}
