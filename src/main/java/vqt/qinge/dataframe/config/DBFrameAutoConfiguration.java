package vqt.qinge.dataframe.config;


import vqt.qinge.dataframe.component.EntityScanner;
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
    EntityScanner entityScanner() {
        return new EntityScanner();
    }
}
