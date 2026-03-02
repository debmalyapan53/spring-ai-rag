package com.example.rag.controller;

import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

/**
 * Naive RAG = Retrievor + Augmentor + Generator
 * Advanced RAG = (Pre-Retrieval) + Retrieval + (Post-Retrieval) + A + G
 * Pre-Retrieval e.g Language Translations via Query Transformers
 * Post-Retrieval e.g PII Masking
 * */


@RestController
@RequestMapping("api")
@AllArgsConstructor(onConstructor = @__(@Autowired))
public class RAGController {


    /**
     * Vector DB = Semantic Search
     * App -> Load Data (Text/PDF/Documents) ---Indexing ---> Chunking----> Vector DB (stores them as embeddings)
     * Question -> App <---- Searches for similar docs ----------> Vector DB
     *             App ------Similar Docs (Context) + Prompt ----> LLM Model
     * Answer <-- App <-----ASSISTANT Response ------------------ LLM Model
     * */

    @Qualifier("ragChatClient")
    private final ChatClient chatClient;

    @GetMapping("/chat/rag")
    public ResponseEntity<String> getSimilarTexts(@RequestHeader("userId") String userId,
                                                        @RequestParam("message") String message) {
        var answer = chatClient.prompt()
                .advisors(a -> a.param(CONVERSATION_ID, userId))
                .user(message)
                .call()
                .content();
        return ResponseEntity.ok(answer);
    }
}
