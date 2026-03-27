package com.example.lowcode;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@MapperScan({
        "com.example.lowcode.modules.system.mapper",
        "com.example.lowcode.modules.lowcode.mapper"
})
@ConfigurationPropertiesScan
public class LowCodeAdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(LowCodeAdminApplication.class, args);
    }
}
