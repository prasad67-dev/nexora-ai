package com.cfs.nexora_ai.config;


import com.cfs.nexora_ai.controller.NexoraAiController;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final NexoraAiController nexoraAiController;

    public WebSocketConfig( NexoraAiController nexoraAiController) {
        this.nexoraAiController = nexoraAiController;

    }


    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(nexoraAiController,"/chat").setAllowedOrigins("*");
    }
}