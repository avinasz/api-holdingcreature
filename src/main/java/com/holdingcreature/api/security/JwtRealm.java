package com.holdingcreature.api.security;


import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import com.holdingcreature.api.model.User;
import com.holdingcreature.api.service.UserService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class JwtRealm extends AuthorizingRealm{

	private final UserService userService;

	@Autowired
	public JwtRealm(UserService userService){
		this.userService=userService;
	}



	@Override
	public boolean supports(AuthenticationToken token) {
		boolean isTokenInstanceOfJwtToken=token instanceof JwtToken;
		log.debug("Token InstanceOf JwtToken: {}",isTokenInstanceOfJwtToken);
	    return isTokenInstanceOfJwtToken;
	}

	@Override
	protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        SimpleAuthorizationInfo simpleAuthorizationInfo = new SimpleAuthorizationInfo();
		String currentUser = (String) principals.getPrimaryPrincipal();
		User user=userService.getUserByUsername(currentUser);
		if(user!=null) {
            simpleAuthorizationInfo.addRole(user.getRole().getName());
		}
        return simpleAuthorizationInfo;
	}

	@Override
	protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token) throws AuthenticationException {
		log.debug("Authentication User");
		SimpleAuthenticationInfo simpleAuthenticationInfo=null;
		try {
			String username=userService.verifyJwt(token.getCredentials().toString());
			log.debug("Username: {}",username);
			simpleAuthenticationInfo=new SimpleAuthenticationInfo(username,token.getCredentials(),JwtRealm.class.getSimpleName());
		}catch(Exception e) {
			log.error("Error Verifying JWT: ",e);
			throw new AuthenticationException("Invalid Token");
		}
		return simpleAuthenticationInfo;
	}
}
