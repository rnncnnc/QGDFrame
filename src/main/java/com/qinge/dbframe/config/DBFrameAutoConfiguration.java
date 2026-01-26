package com.qinge.dbframe.config;


import com.qinge.dbframe.aop.MapperParamAop;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Data: 2026/1/26 20:57
 * @Author: rnncnnc
 * @Description:
 */

@Configuration
public class DBFrameAutoConfiguration {

    @Bean
    MapperParamAop mapperParamAop() {
        return new MapperParamAop();
    }
}
