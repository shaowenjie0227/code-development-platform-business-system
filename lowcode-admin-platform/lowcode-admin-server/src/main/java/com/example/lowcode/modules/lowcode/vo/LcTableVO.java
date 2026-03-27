package com.example.lowcode.modules.lowcode.vo;

import lombok.Data;

import java.util.List;

@Data
public class LcTableVO {

    private Long id;
    private Long appId;
    private String appName;
    private String tableName;
    private String tableComment;
    private String className;
    private String businessName;
    private String functionName;
    private Integer genMode;
    private String tplCategory;
    private Integer hasAudit;
    private Integer status;
    private String remark;
    private List<LcFieldVO> fields;
}
