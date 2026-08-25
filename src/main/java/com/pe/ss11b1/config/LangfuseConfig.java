package com.pe.ss11b1.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LangfuseConfig {

    @Value("${langfuse.host:http://localhost:3000}")
    private String host;

    @Value("${langfuse.public-key}")
    private String publicKey;

    @Value("${langfuse.secret-key}")
    private String secretKey;

    @Bean
    public LangfuseClient langfuseClient() {
        return new LangfuseClient(host, publicKey, secretKey);
    }
}