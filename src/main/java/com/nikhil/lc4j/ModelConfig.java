package com.nikhil.lc4j;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class ModelConfig
{
    public static ChatModel getChatModel()
    {
        return OpenAiChatModel.builder()

                .apiKey("KEY")

                .modelName("gpt-4o-mini")

                .temperature(0.2)

                .build();
    }
}
