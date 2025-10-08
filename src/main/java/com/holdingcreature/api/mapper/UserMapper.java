package com.holdingcreature.api.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Value;

import com.holdingcreature.api.dto.LoginResponseDto;
import com.holdingcreature.api.dto.UserResponseDto;
import com.holdingcreature.api.model.User;

import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Mapper(componentModel = "spring", imports = {Jwts.class, SignatureAlgorithm.class}
//uses = PetBusinessMapper.class
)
public abstract class UserMapper {

@Value("${jwtKey}")
protected String jwtKey;

@Mapping(target = "role", expression = "java(user.getRole().getName())")
@Mapping(target = "token", expression = "java(Jwts.builder().setSubject(user.getUserName()).signWith(SignatureAlgorithm.HS256, jwtKey.getBytes()).compact())")
public abstract LoginResponseDto userToLoginResponseDto(User user);

public abstract UserResponseDto userToUserResponseDto(User user);

}
