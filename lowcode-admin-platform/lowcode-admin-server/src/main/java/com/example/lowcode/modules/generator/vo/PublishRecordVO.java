package com.example.lowcode.modules.generator.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PublishRecordVO {

    private Long id;
    private Long tableId;
    private String publishVersion;
    private String artifactType;
    private String targetSystem;
    private Integer publishStatus;
    private String artifactPath;
    private String createTime;
}
