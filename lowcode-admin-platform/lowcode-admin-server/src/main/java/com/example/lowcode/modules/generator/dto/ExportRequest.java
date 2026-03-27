package com.example.lowcode.modules.generator.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class ExportRequest {

    @NotNull(message = "数据表ID不能为空")
    private Long tableId;
}
