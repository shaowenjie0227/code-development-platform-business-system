package com.example.lowcode.modules.system.vo;

import lombok.Data;

@Data
public class SysMenuVO {

    private Long id;
    private Long parentId;
    private String menuName;
    private Integer menuType;
    private String routePath;
    private String componentPath;
    private String permissionCode;
    private String icon;
    private Integer sortNo;
    private Integer visible;
    private Integer status;
}
