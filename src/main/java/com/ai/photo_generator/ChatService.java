package com.ai.photo_generator;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class ChatService {
    private final ChatModel chatModel;

    public ChatService(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    /**
     * This method uses the OpenAI chat model to get a response based on the
     * provided prompt.
     *
     * @param prompt The input prompt for the chat model.
     * @return The response from the chat model.
     */
    public String getResponse(String prompt) {
        return chatModel.call(prompt);
    }

    /**
     * This method uses the OpenAI chat model with specific options.
     * It sets the model to "gpt-4o" and adjusts the temperature to 0.4.
     *
     * @param prompt The input prompt for the chat model.
     * @return The response from the chat model.
     */
    public String getResponseOptions(String prompt) {
        ChatResponse response = chatModel.call(
                new Prompt(prompt, OpenAiChatOptions.builder()
                        .model("gpt-4o")
                        .temperature(0.4).build()));
        return response.getResult().getOutput().getText();
    }
}
