package com.example.lowcode.modules.lowcode.vo;

import lombok.Data;

@Data
public class LcAppVO {

    private Long id;
    private String appCode;
    private String appName;
    private String packageBase;
    private String moduleName;
    private String tablePrefix;
    private String author;
    private Integer status;
    private String remark;
}
