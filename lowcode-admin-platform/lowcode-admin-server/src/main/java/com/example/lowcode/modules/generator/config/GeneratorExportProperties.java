package com.example.lowcode.modules.generator.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "lowcode.generator.export")
public class GeneratorExportProperties {

    private String backendProjectRoot = "G:/project/business-system/business-server";
    private String frontendProjectRoot = "G:/project/business-system/business-web";
    private String sqlOutputRoot = "G:/project/business-system/sql/generated";
    private Boolean overwrite = true;
}
