package com.example.lowcode.modules.lowcode.vo;

import lombok.Data;

@Data
public class LcFieldVO {

    private Long id;
    private Long tableId;
    private String columnName;
    private String columnComment;
    private String dbType;
    private String javaType;
    private String tsType;
    private Integer columnLength;
    private Integer columnScale;
    private Integer isPk;
    private Integer isRequired;
    private Integer isUnique;
    private Integer isInsert;
    private Integer isEdit;
    private Integer isList;
    private Integer isQuery;
    private String queryType;
    private String htmlType;
    private String dictType;
    private Integer sortNo;
}
