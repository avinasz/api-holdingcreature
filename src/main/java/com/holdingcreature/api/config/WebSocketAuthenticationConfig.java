package com.holdingcreature.api.config;

import java.util.Collection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

import com.holdingcreature.api.service.UserService;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
@EnableWebSocketMessageBroker
@Order(Ordered.HIGHEST_PRECEDENCE + 99)
public class WebSocketAuthenticationConfig implements WebSocketMessageBrokerConfigurer {

    @Autowired
    private UserService userService;

    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        registration.interceptors(new ChannelInterceptor() {
            @Override
            public Message<?> preSend(Message<?> message, MessageChannel channel) {
                StompHeaderAccessor accessor =
                        MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);
                if (StompCommand.CONNECT.equals(accessor.getCommand())) {
                    List<String> authorization = accessor.getNativeHeader("X-Authorization");
                    log.debug("X-Authorization.........: {}", authorization);
                    String accessToken = authorization.get(0).split(" ")[1];
                    String username = userService.verifyJwt(accessToken);
                    AuthenticationInfo authenticationInfo = new AuthenticationInfo();
                    authenticationInfo.setAuthenticated(true);
                    authenticationInfo.setName(username);
                    authenticationInfo.setPrincipal(username);
                    authenticationInfo.setCredentials(username);
                    accessor.setUser(authenticationInfo);
                }
                return message;
            }
        });
    }
}

@Data
class AuthenticationInfo implements Authentication {

    Collection<? extends GrantedAuthority> authorities;
    private boolean authenticated;
    private String name;
    private String credentials;
    private String principal;
    private String details;

}
