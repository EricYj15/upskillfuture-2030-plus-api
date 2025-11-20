package com.upskillfuture.upskillfuture2030plus.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public GroupedOpenApi upskillFutureApi() {
        return GroupedOpenApi.builder()
                .group("UpskillFuture 2030+")
                .packagesToScan("com.upskillfuture.upskillfuture2030plus")
                .build();
    }
}
