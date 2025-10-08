package com.holdingcreature.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.dto.ApiResponse;
import com.holdingcreature.api.dto.UserResponseDto;
import com.holdingcreature.api.mapper.UserMapper;
import com.holdingcreature.api.model.User;
import com.holdingcreature.api.repository.UserRepository;
import com.holdingcreature.api.service.UserService;
import com.holdingcreature.api.util.MiscUtil;
import com.holdingcreature.api.util.Urls;

import java.io.IOException;

import javax.validation.Valid;

@RestController
@RequestMapping
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserMapper userMapper;
    
    @Autowired
	private MiscUtil miscUtil;
    
    @Autowired
    private UserRepository userRepository;



	@GetMapping(Urls.READ_USER)
	public ResponseEntity<ApiResponse<UserResponseDto>> getUser(@PathVariable String userId){
		User user = userService.getUserById(userId);
		return ResponseEntity
				.ok(ApiResponse.forSuccess(ErrorCode.OK.getCode(), userMapper.userToUserResponseDto(user)));
	}

}
