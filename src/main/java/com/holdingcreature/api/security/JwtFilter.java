package com.holdingcreature.api.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.holdingcreature.api.constant.ErrorCode;
import com.holdingcreature.api.dto.ApiResponse;
import com.holdingcreature.api.exception.InvalidDataException;

import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.web.filter.authc.BasicHttpAuthenticationFilter;
import org.apache.shiro.web.util.WebUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Slf4j
public class JwtFilter extends BasicHttpAuthenticationFilter {

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    protected boolean isLoginAttempt(ServletRequest request, ServletResponse response) {
        log.debug("##########login attempt###########");
        return true;
    }

    @Override
    protected boolean executeLogin(ServletRequest request, ServletResponse response) throws Exception {
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        if (httpServletRequest.getHeader("Authorization") == null) {
            throw new InvalidDataException(ErrorCode.NOT_AUTHENTICATED.getCode(), ErrorCode.NOT_AUTHENTICATED.name(), "Please Provide Valid Token");
        }
        String authorization = httpServletRequest.getHeader("Authorization").replace("Bearer ", "");
        log.debug("Token: {}", authorization);
        JwtToken token = new JwtToken(authorization);
        getSubject(request, response).login(token);
        return true;
    }

//    @Override
//    protected boolean isAccessAllowed(ServletRequest request, ServletResponse response, Object mappedValue) {
//        if (isLoginAttempt(request, response)) {
//            try {
//                executeLogin(request, response);
//            } catch (Exception e) {
//                sendChallenge(request, response);
//                return false;
//            }
//        }
//        return true;
//    }

    @Override
    protected boolean onAccessDenied(ServletRequest request, ServletResponse response) throws Exception {
        boolean loggedIn = false;
        if (this.isLoginAttempt(request, response)) {
            try {
                loggedIn = this.executeLogin(request, response);
            } catch (Exception e) {
                log.error("Error Logging In: ", e);
            }
        }
        if (!loggedIn) {
            this.sendChallenge(request, response);
        }
        return loggedIn;
    }

    @Override
    protected boolean preHandle(ServletRequest request, ServletResponse response) throws Exception {
        HttpServletRequest httpServletRequest = (HttpServletRequest) request;
        HttpServletResponse httpServletResponse = (HttpServletResponse) response;
        httpServletResponse.setHeader("Access-control-Allow-Origin", httpServletRequest.getHeader("Origin"));
        httpServletResponse.setHeader("Access-Control-Allow-Methods", "GET,POST,OPTIONS,PUT,DELETE");
        httpServletResponse.setHeader("Access-Control-Allow-Headers", httpServletRequest.getHeader("Access-Control-Request-Headers"));
        if (httpServletRequest.getMethod().equals(RequestMethod.OPTIONS.name())) {
            httpServletResponse.setStatus(HttpStatus.OK.value());
            return false;
        }
        return super.preHandle(request, response);
    }

    @Override
    protected boolean sendChallenge(ServletRequest request, ServletResponse response) {
        log.debug("Sending challenge");
        HttpServletResponse httpResponse = WebUtils.toHttp(response);
        httpResponse.setStatus(ErrorCode.NOT_AUTHENTICATED.getHttpStatus().value());
        String authcHeader = getAuthcScheme() + " realm=\"" + getApplicationName() + "\"";
        httpResponse.setHeader(AUTHENTICATE_HEADER, authcHeader);
        httpResponse.setContentType("application/json");
        ApiResponse<?> apiResponse = null;
        if (getAuthzHeader(request) == null) {
            apiResponse = ApiResponse.forError(ErrorCode.NOT_AUTHENTICATED.getCode(), ErrorCode.NOT_AUTHENTICATED.name(), "You don't seem to be providing Authorization Token. Please Provide Token");
        } else {
            apiResponse = ApiResponse.forError(ErrorCode.NOT_AUTHENTICATED.getCode(), ErrorCode.NOT_AUTHENTICATED.name(), "Please Provide Valid Token");
        }
        try {
            httpResponse.getWriter().println(objectMapper.writeValueAsString(apiResponse));
        } catch (IOException e) {
            log.error("Error Sending Challenge", e);
        }
        return false;
    }
}
