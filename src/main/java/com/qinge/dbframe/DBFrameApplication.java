package com.qinge.dbframe;


/**
 * @Data: 2026/1/27 15:28
 * @Author: rnncnnc
 * @Description:
 */

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.qinge.dbframe.mapper")
public class DBFrameApplication {

    public static void main(String[] args) {
        SpringApplication.run(DBFrameApplication.class, args);
    }
}
