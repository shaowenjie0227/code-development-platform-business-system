package com.example.lowcode.modules.generator.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GeneratorFieldModel {

    private String columnName;
    private String columnComment;
    private String javaType;
    private String dbType;
    private Integer isPk;
    private String javaFieldName;
}
