package com.example.rag.config;

import org.springframework.ai.chat.cache.semantic.SemanticCacheAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClientBuilderCustomizer;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
//import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class RAGChatClientConfig {

//    @Bean(name = "ragChatClient")
//    public ChatClient chatMemoryClient(OllamaChatModel chatModel,
//                                       MessageChatMemoryAdvisor memoryAdvisor,
//                                       SimpleLoggerAdvisor loggerAdvisor,
//                                       VectorStore vectorStore) {
//        var searchRequest = SearchRequest.builder()
//                .topK(3)
//                .similarityThreshold(0.5)
//                .build();
//        var questionAnswerAdvisor = QuestionAnswerAdvisor
//                .builder(vectorStore)
//                .searchRequest(searchRequest)
//                .build();
//        return ChatClient.builder(chatModel)
//                .defaultAdvisors(List.of(loggerAdvisor, memoryAdvisor, questionAnswerAdvisor))
//                .build();
//    }

    @Bean(name = "ragChatClient")
    public ChatClient ragChatClient(OllamaChatModel chatModel,
                                    MessageChatMemoryAdvisor memoryAdvisor,
                                    SimpleLoggerAdvisor loggerAdvisor,
                                    RetrievalAugmentationAdvisor retrievalAugmentationAdvisor,
                                    ObjectProvider<ChatClientBuilderCustomizer> customizers) {
        var builder = ChatClient.builder(chatModel)
                .defaultAdvisors(List.of(loggerAdvisor, memoryAdvisor, retrievalAugmentationAdvisor));

        customizers.orderedStream().forEach(customizer -> customizer.customize(builder));
        return builder.build();
    }

    @Bean
    @ConditionalOnProperty(prefix = "semantic-cache", name = "enabled", havingValue = "true")
    ChatClientBuilderCustomizer semanticCacheCustomizer(SemanticCacheAdvisor semanticCacheAdvisor) {
        return builder -> builder.defaultAdvisors(semanticCacheAdvisor);
    }

}
