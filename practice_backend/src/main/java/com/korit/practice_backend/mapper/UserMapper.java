package com.korit.practice_backend.mapper;

import com.korit.practice_backend.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {

    int insert(UserEntity userEntity);
    UserEntity findAllByUsername(@Param("username") String username);

}
