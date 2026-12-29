package com.example.rag.config;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import redis.clients.jedis.RedisClient;
import org.springframework.ai.chat.cache.semantic.SemanticCache;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.redis.cache.semantic.DefaultSemanticCache;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SemanticCacheConfig {

    @Bean
    @ConditionalOnProperty(prefix = "semantic-cache", name = "redis", havingValue = "true")
    public RedisClient redisClient(
            @Value("${spring.data.redis.host:localhost}") String redisHost,
            @Value("${spring.data.redis.port:6379}") int redisPort
    ) {
        return RedisClient.create("redis://" + redisHost + ":" + redisPort);
    }

    @Bean
    @ConditionalOnProperty(prefix = "semantic-cache", name = "redis", havingValue = "true")
    public SemanticCache redisSemanticCache(RedisClient redisClient, EmbeddingModel embeddingModel) {
        return DefaultSemanticCache.builder()
                .jedisClient(redisClient)
                .embeddingModel(embeddingModel)
                .similarityThreshold(0.9)
                .indexName("semantic_cache_index")
                .prefix("cache:")
                .build();
    }

    @Bean
    @ConditionalOnProperty(prefix = "semantic-cache", name = "qdrant", havingValue = "true")
    public SemanticCache vectorSemanticCache(@Qualifier("cacheVectorStore") VectorStore vectorStore, EmbeddingModel embeddingModel) {
        return DefaultSemanticCache.builder()
                .vectorStore(vectorStore)
                .embeddingModel(embeddingModel)
                .similarityThreshold(0.8)
                .build();
    }
}
