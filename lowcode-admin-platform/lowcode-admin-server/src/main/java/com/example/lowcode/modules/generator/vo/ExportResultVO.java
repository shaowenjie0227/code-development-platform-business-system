package com.example.lowcode.modules.generator.vo;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ExportResultVO {

    private Long tableId;
    private String tableName;
    private String sqlFile;
    private List<String> backendFiles;
    private List<String> frontendFiles;
}
