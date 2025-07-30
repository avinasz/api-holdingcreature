package com.holdingcreature.api.exceptionhandler;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.holdingcreature.api.dto.ApiResponse;
import com.holdingcreature.api.dto.ValidationError;
import com.holdingcreature.api.exception.DuplicateValueException;
import com.holdingcreature.api.exception.IllegalAttemptException;
import com.holdingcreature.api.exception.InvalidDataException;
import com.holdingcreature.api.exception.NotFoundException;
import com.holdingcreature.api.util.WebUtil;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Slf4j
@ControllerAdvice
public class Exceptionhandler {

    private final MessageSource messageSource;

    @Autowired
    public Exceptionhandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ExceptionHandler({MethodArgumentNotValidException.class})
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ResponseEntity<ApiResponse<?>> handleMethodArgumentNotValidException(HttpServletRequest request, HttpServletResponse response, MethodArgumentNotValidException methodArgumentNotValidException) {
        logError(request,response,methodArgumentNotValidException);
        BindingResult result = methodArgumentNotValidException.getBindingResult();
        List<FieldError> fieldErrors = result.getFieldErrors();
        return processFieldErrors(fieldErrors);
    }

    private ResponseEntity<ApiResponse<?>> processFieldErrors(List<FieldError> fieldErrors) {
        List<ValidationError> validationErrors = new ArrayList<ValidationError>();
        for (FieldError fieldError : fieldErrors) {
            ValidationError validationError = new ValidationError();
            String localizedErrorMessage = resolveLocalizedErrorMessage(fieldError);
            validationError.setField(fieldError.getField());
            validationError.setMessage(localizedErrorMessage);
            validationError.setValue(String.valueOf(fieldError.getRejectedValue()));
            validationErrors.add(validationError);
        }
        ApiResponse<List<ValidationError>> errorResponse = ApiResponse.forErrorWithBody(400, "Error Validating Request", validationErrors);
        return ResponseEntity.badRequest().body(errorResponse);
    }

    private String resolveLocalizedErrorMessage(FieldError fieldError) {
        Locale currentLocale = LocaleContextHolder.getLocale();
        String localizedErrorMessage = this.messageSource.getMessage(fieldError, currentLocale);
        if (localizedErrorMessage.equals(fieldError.getDefaultMessage())) {
            String[] fieldErrorCodes = fieldError.getCodes();
            localizedErrorMessage = fieldErrorCodes[0];
        }
        return localizedErrorMessage;
    }

    @ExceptionHandler({MissingServletRequestParameterException.class})
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ResponseEntity<ApiResponse<?>> handleMissingServletRequestParameterException(HttpServletRequest request, HttpServletResponse response, MissingServletRequestParameterException missingServletRequestParameterException) {
        logError(request,response,missingServletRequestParameterException);
        ValidationError validationError = new ValidationError();
        validationError.setField(missingServletRequestParameterException.getParameterName());
        validationError.setMessage(messageSource.getMessage("RequestParam." + missingServletRequestParameterException.getParameterName(), null, Locale.ENGLISH));
        ApiResponse<ValidationError> errorResponse = ApiResponse.forErrorWithBody(400, "Error Validating Request", validationError);
        return ResponseEntity.badRequest().body(errorResponse);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ResponseEntity<ApiResponse<?>> handleHttpMessageNotReadableException(HttpServletRequest request, HttpServletResponse response, HttpMessageNotReadableException exception) {
        logError(request,response,exception);
        ApiResponse<?> apiResponse = ApiResponse.forError(400, "ERROR READING PAYLOAD", "Please Provide Valid Payload");
        return ResponseEntity.badRequest().body(apiResponse);
    }

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ResponseEntity<ApiResponse<?>> handleNotFoundException(HttpServletRequest request, HttpServletResponse response, NotFoundException exception) {
        logError(request,response,exception);
        ApiResponse<?> apiResponse = ApiResponse.forError(exception.getErrorCode(), exception.getErrorDescription(), exception.getMessage());
        return ResponseEntity.badRequest().body(apiResponse);
    }

    @ExceptionHandler(DuplicateValueException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ResponseEntity<ApiResponse<?>> handleDuplicateValueException(HttpServletRequest request, HttpServletResponse response, DuplicateValueException exception) {
        logError(request,response,exception);
        ApiResponse<?> apiResponse = ApiResponse.forError(exception.getErrorCode(), exception.getErrorDescription(), exception.getMessage());
        return ResponseEntity.badRequest().body(apiResponse);
    }

    @ExceptionHandler(InvalidDataException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ResponseEntity<ApiResponse<?>> handleInvalidDataException(HttpServletRequest request, HttpServletResponse response, InvalidDataException exception) {
        logError(request,response,exception);
        ApiResponse<?> apiResponse = ApiResponse.forError(exception.getErrorCode(), exception.getErrorDescription(), exception.getMessage());
        return ResponseEntity.badRequest().body(apiResponse);
    }

    @ExceptionHandler(IllegalAttemptException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ResponseEntity<ApiResponse<?>> handleIllegalAttemptException(HttpServletRequest request, HttpServletResponse response, IllegalAttemptException exception) {
        logError(request,response,exception);
        ApiResponse<?> apiResponse = ApiResponse.forError(exception.getErrorCode(), exception.getErrorDescription(), exception.getMessage());
        return ResponseEntity.badRequest().body(apiResponse);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(code = HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<ApiResponse<?>> handleException(HttpServletRequest request, HttpServletResponse response, Exception exception) {
        logError(request,response,exception);
        ApiResponse<?> apiResponse = ApiResponse.forError(500, "ERROR PROCESSING REQUEST", "Please Contact Support");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse);
    }

    private void logError(HttpServletRequest request, HttpServletResponse response, Exception exception){
        String requestPayload = WebUtil.getRequestPayload(request);
        String responsePayload = WebUtil.getResponsePayload(response);
        String queryString = WebUtil.getQueryString(request);
        log.error("Error Processing Request, URL: {}, QueryString: {}, Request Payload: {}, Response Payload: {}",
                request.getRequestURL().toString(), queryString, requestPayload, responsePayload, exception);
    }
}