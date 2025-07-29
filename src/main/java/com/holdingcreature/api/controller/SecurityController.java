package com.holdingcreature.api.controller;


import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.dto.ApiResponse;
import com.holdingcreature.api.dto.LoginRequestDto;
import com.holdingcreature.api.dto.LoginResponseDto;
import com.holdingcreature.api.mapper.UserMapper;
import com.holdingcreature.api.model.User;
import com.holdingcreature.api.service.UserService;
import com.holdingcreature.api.util.Urls;

@Slf4j
@RestController
public class SecurityController {

    private final UserService userService;
    private final UserMapper userMapper;

    @Autowired
    public SecurityController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @PostMapping(value = Urls.LOGIN, consumes = {MediaType.APPLICATION_JSON_VALUE}, produces = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<ApiResponse<LoginResponseDto>> login(@RequestBody LoginRequestDto loginRequestDto) {
        log.debug("Login Request: {}", loginRequestDto);
        User user = userService.login(loginRequestDto.getUsername(), loginRequestDto.getPassword());
        System.out.println("..........."+user.getId());
        return ResponseEntity.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(), userMapper.userToLoginResponseDto(user)));
    }
}
