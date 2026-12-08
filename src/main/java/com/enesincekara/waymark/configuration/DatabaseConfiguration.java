package com.enesincekara.waymark.configuration;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class DatabaseConfiguration {

    @Bean(destroyMethod = "close")
    public HikariDataSource dataSource(Environment environment){
        HikariConfig configuration = new HikariConfig();

        configuration.setJdbcUrl(environment.getRequiredProperty("WAYMARK_DB_URL"));

        configuration.setUsername(environment.getRequiredProperty("WAYMARK_DB_USERNAME"));

        configuration.setPassword(
                environment.getRequiredProperty("WAYMARK_DB_PASSWORD")
        );

        return new HikariDataSource(configuration);
    }
}
