package com.example.lowcode.modules.lowcode.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class LcAppCreateRequest {

    @NotBlank(message = "应用编码不能为空")
    private String appCode;

    @NotBlank(message = "应用名称不能为空")
    private String appName;

    @NotBlank(message = "基础包名不能为空")
    private String packageBase;

    @NotBlank(message = "模块名不能为空")
    private String moduleName;

    private String tablePrefix;
    private String author;
    private String remark;
}
