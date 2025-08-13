package com.chat.realtimechatapp;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker // Enables WebSocket message handling, backed by a message broker.
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Registers a WebSocket endpoint that clients will use to connect to our server.
        // withSockJS() provides a fallback for browsers that don't support WebSocket.
        registry.addEndpoint("/ws").withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Defines that messages whose destination starts with "/app" should be routed to message-handling methods (in our controller).
        registry.setApplicationDestinationPrefixes("/app");

        // Defines that messages whose destination starts with "/topic" should be routed to the message broker.
        // The broker broadcasts messages to all connected clients who are subscribed to a particular topic.
        registry.enableSimpleBroker("/topic");
    }
}