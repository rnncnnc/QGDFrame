package com.qinge.dbframe.config;


import com.qinge.dbframe.component.EntityScanner;
import jakarta.persistence.EntityManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Data: 2026/1/27 20:28
 * @Author: rnncnnc
 * @Description:
 */

@Configuration
public class DBFrameAutoConfiguration {

    @Bean
    EntityScanner entityScanner(EntityManager entityManager) {
        return new EntityScanner(entityManager);
    }
}
