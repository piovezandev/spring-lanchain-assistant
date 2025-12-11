package br.com.piovezandev.springlangchainassistant.config;

import br.com.piovezandev.springlangchainassistant.service.AssistantService;
import br.com.piovezandev.springlangchainassistant.utils.AssistantTools;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AssistantConfiguration {

    @Bean
    ChatMemory chatMemory() {
        return MessageWindowChatMemory.withMaxMessages(10);
    }

    @Bean
    AssistantService assistant(OpenAiChatModel model, AssistantTools tools, ChatMemory chatMemory){
    return AiServices.builder(AssistantService.class)
            .chatLanguageModel(model)
            .tools(tools)
            .chatMemoryProvider(memory -> chatMemory)
            .build();
    }

}