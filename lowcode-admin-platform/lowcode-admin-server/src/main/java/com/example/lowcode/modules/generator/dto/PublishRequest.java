package com.example.lowcode.modules.generator.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class PublishRequest {

    @NotNull(message = "数据表ID不能为空")
    private Long tableId;

    @NotBlank(message = "产物类型不能为空")
    private String artifactType;
}
