package com.korit.practice_backend.exception;

import com.korit.practice_backend.dto.ValidErrorRespDto;
import lombok.Getter;

public class DuplicatedException extends RuntimeException{
    @Getter
    private ValidErrorRespDto validErrorRespDto;

    public DuplicatedException(String message, String fieldName) {
        super(message);
        this.validErrorRespDto = new ValidErrorRespDto(fieldName, message);
    }
}
