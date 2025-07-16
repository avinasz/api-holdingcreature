package com.holdingcreature.api.config;


import org.apache.shiro.cache.CacheManager;
import org.apache.shiro.cache.MemoryConstrainedCacheManager;
import org.apache.shiro.realm.Realm;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.spring.web.config.DefaultShiroFilterChainDefinition;
import org.apache.shiro.spring.web.config.ShiroFilterChainDefinition;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.holdingcreature.api.security.JwtFilter;
import com.holdingcreature.api.security.JwtRealm;
import com.holdingcreature.api.service.UserService;

import javax.servlet.Filter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Configuration
public class SecurityConfig {

	@Bean
	public Realm realm(UserService userService) {
		return new JwtRealm(userService);
	}

	@Bean
	public ShiroFilterFactoryBean shiroFilterFactoryBean(DefaultWebSecurityManager securityManager) {
		ShiroFilterFactoryBean shiroFilter = new ShiroFilterFactoryBean();
		shiroFilter.setSecurityManager(securityManager);
		Map<String, Filter> filters = new HashMap<String, Filter>();
		filters.put("jwt", jwtFilter());
		shiroFilter.setFilters(filters);
		Map<String, String> pathDefinitions = new LinkedHashMap<>();
		pathDefinitions.put("/api/**", "jwt");
		shiroFilter.setFilterChainDefinitionMap(pathDefinitions);
		return shiroFilter;
	}

	@Bean
	JwtFilter jwtFilter() {
		return new JwtFilter();
	}

	@Bean
	protected CacheManager cacheManager() {
		return new MemoryConstrainedCacheManager();
	}
}
