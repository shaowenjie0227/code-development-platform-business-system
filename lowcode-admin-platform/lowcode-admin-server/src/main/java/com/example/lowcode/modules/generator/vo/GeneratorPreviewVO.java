package com.example.lowcode.modules.generator.vo;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class GeneratorPreviewVO {

    private Long tableId;
    private String tableName;
    private String className;
    private String createTableSql;
    private List<GeneratedFileVO> backendFiles;
    private List<GeneratedFileVO> frontendFiles;
}
