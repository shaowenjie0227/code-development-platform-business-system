package com.example.lowcode.modules.system.vo;

import lombok.Data;

@Data
public class SysRoleVO {

    private Long id;
    private String roleCode;
    private String roleName;
    private String remark;
    private Integer status;
}
