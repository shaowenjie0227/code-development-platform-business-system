package com.example.lowcode.modules.lowcode.dto;

import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class LcTableCreateRequest {

    @NotNull(message = "应用ID不能为空")
    private Long appId;

    @NotBlank(message = "表名不能为空")
    private String tableName;

    @NotBlank(message = "表注释不能为空")
    private String tableComment;

    @NotBlank(message = "类名不能为空")
    private String className;

    @NotBlank(message = "业务名不能为空")
    private String businessName;

    @NotBlank(message = "功能名不能为空")
    private String functionName;

    @NotNull(message = "生成方式不能为空")
    private Integer genMode;

    @NotBlank(message = "模板类别不能为空")
    private String tplCategory;

    @NotNull(message = "是否启用审核不能为空")
    private Integer hasAudit;

    private String remark;

    @Valid
    @NotEmpty(message = "字段列表不能为空")
    private List<LcFieldSaveRequest> fields;
}
