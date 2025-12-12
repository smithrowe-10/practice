package com.korit.practice_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ValidErrorRespDto {

    private final String fieldName;
    private final String message;

}
