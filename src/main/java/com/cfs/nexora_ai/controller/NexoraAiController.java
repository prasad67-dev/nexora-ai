
package com.cfs.nexora_ai.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class NexoraAiController extends TextWebSocketHandler {

    @Value("${gemini.api.key}")
    private String apiKey;

    private static final String GEMINI_URL =
            "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";

    private final RestClient restClient = RestClient.create();

    @Override
    protected void handleTextMessage(
            WebSocketSession session,
            TextMessage message) throws Exception {

        String userInput = message.getPayload().trim();

        System.out.println("Original User Input: " + userInput);

        String response = callGeminiForAnswer(userInput);

        session.sendMessage(new TextMessage(response));
    }

    private String callGeminiForAnswer(String userInput) {

        try {

            String jsonPayload = """
                    {
                        "contents": [
                            {
                                "parts": [
                                    {
                                        "text": "%s"
                                    }
                                ]
                            }
                        ]
                    }
                    """.formatted(
                    userInput.replace("\\", "\\\\")
                            .replace("\"", "\\\"")
                            .replace("\n", "\\n")
            );

            System.out.println("Gemini Request: " + jsonPayload);

            String url = GEMINI_URL + "?key=" + apiKey;

            String response = restClient.post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(jsonPayload)
                    .retrieve()
                    .body(String.class);

            return response != null ? response : "Empty response from Gemini";

        } catch (Exception e) {

            e.printStackTrace();

            return "Gemini API call failed: " + e.getMessage();
        }
    }
}
