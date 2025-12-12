package com.korit.practice_backend.service;

import com.korit.practice_backend.dto.SignupReqDto;
import com.korit.practice_backend.entity.UserEntity;
import com.korit.practice_backend.exception.DuplicatedException;
import com.korit.practice_backend.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;

    public int createUser(SignupReqDto dto) {
        UserEntity userEntity = dto.toEntity();
        userMapper.insert(userEntity);
        return userEntity.getUserId();
    }

    public void duplicatedUsername(String username){
        UserEntity foundUser = userMapper.findAllByUsername(username);

        if (foundUser != null) {
            throw new DuplicatedException("username", "이미 존재하는 사용자이름입니다.");
        }
    }

}
