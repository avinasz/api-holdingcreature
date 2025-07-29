package com.holdingcreature.api.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.dto.ApiResponse;
import com.holdingcreature.api.dto.OtpRequestDto;
import com.holdingcreature.api.dto.OtpVerifyRequestDto;
import com.holdingcreature.api.service.SignUpService;
import com.holdingcreature.api.service.UserService;
import com.holdingcreature.api.util.Urls;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@Validated
@Slf4j
public class SmsController {

//    @Autowired
//    private SmsService smsService;

    @Autowired
    private UserService userService;

    @Autowired
    private SignUpService signUpService;

    @PostMapping(value = Urls.SEND_OTP, produces = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<ApiResponse<?>> sendOtp(@RequestBody @Valid OtpRequestDto otpRequestDto) throws JsonProcessingException {
//        if (smsService.checkIfRecentOtpSent(otpDto.getClientId(), otpDto.getPhoneNumber())) {
//            return ResponseEntity.status(ErrorCode.OTP_ALREADY_SENT.getHttpStatus())
//                    .body(ApiResponse.forError(ErrorCode.OTP_ALREADY_SENT.getCode(),
//                            ErrorCode.OTP_ALREADY_SENT.name(),
//                            ErrorCode.OTP_ALREADY_SENT.getMessage()));
//        }
//        if (!PasswordValidator.isValidPassword(otpRequestDto.getPassword())) {
//            return ResponseEntity.status(ErrorCode.PASSWORD_QUALITY_NOT_MET.getHttpStatus()).body(ApiResponse.forErrorWithBody(
//                    ErrorCode.PASSWORD_QUALITY_NOT_MET.getCode(),
//                    ErrorCode.PASSWORD_QUALITY_NOT_MET.name(),
//                    ErrorCode.PASSWORD_QUALITY_NOT_MET.getMessage()));
//
//        } else if (userService.userExistByUsername(otpRequestDto.getEmail())) {
//            return ResponseEntity.status(ErrorCode.ALREADY_EXISTS.getHttpStatus())
//                    .body(ApiResponse.forError(ErrorCode.ALREADY_EXISTS.getCode(),
//                            ErrorCode.ALREADY_EXISTS.name(),
//                            String.format(ErrorCode.ALREADY_EXISTS.getMessage(),"email")));
//
//        }
       // SmsResponse smsResponse = smsService.sendOtp(otpRequestDto);
      //  if (smsResponse.getResponseCode() == 200) {
            return ResponseEntity.ok(ApiResponse.forSuccessWithoutBody(ErrorCode.OK.getCode()));
//        } else {
//            SparrowError sparrowError = SparrowError.getErrorDetail(smsResponse.getResponseCode());
//            if (sparrowError != null) {
//                return ResponseEntity.status(sparrowError.getHttpStatus()).body(ApiResponse.forError(sparrowError.getCode(), sparrowError.getErrorDescription()));
//            } else {
//                return ResponseEntity.internalServerError().body(ApiResponse.forError(ErrorCode.INTERNAL_SERVER_ERROR.getCode(), "Unknown Error Occurred"));
//            }
        //}
    }

    @PostMapping(value = Urls.VERIFY_OTP, produces = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<ApiResponse<?>> isValidOtp(@RequestBody @Valid OtpVerifyRequestDto otpVerifyRequestDto) {
        if (!(otpVerifyRequestDto.getCode().equals("0000"))) {
            return ResponseEntity.status(ErrorCode.INVALID_OTP.getHttpStatus()).body(ApiResponse.forError(ErrorCode.INVALID_OTP.getCode(), ErrorCode.INVALID_OTP.name()));
        }else if (userService.userExistByUsername(otpVerifyRequestDto.getEmail())) {
            return ResponseEntity.status(ErrorCode.ALREADY_EXISTS.getHttpStatus())
                    .body(ApiResponse.forError(ErrorCode.ALREADY_EXISTS.getCode(),
                            ErrorCode.ALREADY_EXISTS.name(),
                            String.format(ErrorCode.ALREADY_EXISTS.getMessage(),"email")));

        }
        signUpService.addPetBusinesswithUser(otpVerifyRequestDto);
        return ResponseEntity.ok(ApiResponse.forSuccessWithoutBody(ErrorCode.OK.getCode()));
    }

}
