package com.example.lowcode.modules.lowcode.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class LcFieldSaveRequest {

    private Long id;

    @NotBlank(message = "字段名不能为空")
    private String columnName;

    @NotBlank(message = "字段注释不能为空")
    private String columnComment;

    @NotBlank(message = "数据库类型不能为空")
    private String dbType;

    @NotBlank(message = "Java类型不能为空")
    private String javaType;

    @NotBlank(message = "TS类型不能为空")
    private String tsType;

    private Integer columnLength;
    private Integer columnScale;

    @NotNull(message = "是否主键不能为空")
    private Integer isPk;

    @NotNull(message = "是否必填不能为空")
    private Integer isRequired;

    @NotNull(message = "是否唯一不能为空")
    private Integer isUnique;

    @NotNull(message = "新增表单显示不能为空")
    private Integer isInsert;

    @NotNull(message = "编辑表单显示不能为空")
    private Integer isEdit;

    @NotNull(message = "列表显示不能为空")
    private Integer isList;

    @NotNull(message = "查询显示不能为空")
    private Integer isQuery;

    private String queryType;

    @NotBlank(message = "表单组件类型不能为空")
    private String htmlType;

    private String dictType;

    @NotNull(message = "排序不能为空")
    private Integer sortNo;
}
