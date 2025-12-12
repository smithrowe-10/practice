package com.korit.practice_backend.controller;

import com.korit.practice_backend.dto.SignupReqDto;
import com.korit.practice_backend.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/practice/signup")
    public void create(@Valid @RequestBody SignupReqDto dto) {
        userService.duplicatedUsername(dto.getUsername());
        userService.createUser(dto);
    }

}
