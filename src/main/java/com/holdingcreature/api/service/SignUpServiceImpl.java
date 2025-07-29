package com.holdingcreature.api.service;

import javax.transaction.Transactional;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.holdingcreature.api.constant.UserRole;
import com.holdingcreature.api.dto.OtpVerifyRequestDto;
import com.holdingcreature.api.model.PetBusiness;
import com.holdingcreature.api.model.Role;
import com.holdingcreature.api.model.User;
import com.holdingcreature.api.repository.PetBusinessRepository;
import com.holdingcreature.api.util.MiscUtil;

@Service
public class SignUpServiceImpl implements SignUpService {
	
	@Autowired
	UserService userService;
	
	@Autowired
	RoleService roleService;
	
	@Autowired
	MiscUtil miscUtil;
	
	@Autowired
	PetBusinessRepository petBusinessRepository;

	@Override
	@Transactional
	public PetBusiness addPetBusinesswithUser(@Valid OtpVerifyRequestDto otpVerifyRequestDto) {
        User user = new User();
        Role role = roleService.getRoleByName(UserRole.PET_BUSINESS_OWNER.getName());
        if (role == null) {
            role = new Role();
            role.setId(miscUtil.generateId());
            role.setName(UserRole.PET_BUSINESS_OWNER.getName());
            role = roleService.save(role);
        }
        user.setId(miscUtil.generateId());
        user.setEmail(otpVerifyRequestDto.getEmail());
        user.setPassword(otpVerifyRequestDto.getPassword());
        user.setPhoneNumber(otpVerifyRequestDto.getPhoneNumber());
        user.setUserName(otpVerifyRequestDto.getEmail());
        user.setRole(role);
        userService.saveUser(user);

        PetBusiness petBusiness = new PetBusiness();
        petBusiness.setId(miscUtil.generateId());
        petBusiness.setName(otpVerifyRequestDto.getName());
        petBusiness.setUser(user);
        petBusiness.setBlueTick(false);
        petBusiness.setVerified(false);
        return petBusinessRepository.save(petBusiness);
    }

}
