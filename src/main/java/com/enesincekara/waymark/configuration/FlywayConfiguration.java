package com.enesincekara.waymark.configuration;

import org.springframework.boot.flyway.autoconfigure.FlywayConfigurationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FlywayConfiguration {

    @Bean
    public FlywayConfigurationCustomizer flywayConfigurationCustomizer(){
        return configuration -> {
            configuration.defaultSchema("waymark");
            configuration.schemas("waymark");
            configuration.createSchemas(true);
            configuration.locations("classpath:db/migration");
            configuration.validateOnMigrate(true);
            configuration.cleanDisabled(true);
        };
    }
}
