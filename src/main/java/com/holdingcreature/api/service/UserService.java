package com.holdingcreature.api.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.holdingcreature.api.model.User;




public interface UserService {
	public User getUserByUsername(String username);

	public User getUserByUsernameAndPassword(String username, String password);

	public User saveUser(User user);

	public void deleteUser(String id);

	public User getUserById(String id);

	public String hashPassword(String userSalt, String enteredPassword);

	public Boolean userExistByUsername(String username);
	public User login(String username,String password);
	public String verifyJwt(String token);

	public User changePassword(String userName, String oldPassword, String newPassword);

	public User verifyAccount(String username,String clientId);
//
//	public User verifyCode(String username, VerifyCodeDto verifyCodeDto);
//
//	public User resetPassword(String username, ResetPasswordDto resetPasswordDto);
//
//	public User updateGeneralInformation(String userId, UserGeneralInfoDto userGeneralInfo);
	
	public User upLoadImage(String userId, MultipartFile imageFile) throws IOException;
	
	public User uploadCover(String userId, MultipartFile coverImage) throws IOException;

	
	
	
	
}
