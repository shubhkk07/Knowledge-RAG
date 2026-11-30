package com.unify.voiceagent.voiceagent.config;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class PgVectorConfig {

    @Bean
    public VectorStore vectorStore(
            @Qualifier("vectorJdbcTemplate")
            JdbcTemplate jdbcTemplate,
            EmbeddingModel embeddingModel) {

        return PgVectorStore.builder(
                        jdbcTemplate,
                        embeddingModel
                )
                .dimensions(1536)
                .initializeSchema(true)
                .build();
    }
}