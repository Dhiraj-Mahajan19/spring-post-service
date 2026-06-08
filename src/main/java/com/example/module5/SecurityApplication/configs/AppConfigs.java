package com.example.module5.SecurityApplication.configs;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
public class AppConfigs {

    @Bean
    ModelMapper getMapper() {
        return new ModelMapper();
    }

}
