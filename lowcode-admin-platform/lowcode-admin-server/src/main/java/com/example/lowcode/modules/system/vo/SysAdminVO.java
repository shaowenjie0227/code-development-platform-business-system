package com.example.lowcode.modules.system.vo;

import lombok.Data;

@Data
public class SysAdminVO {

    private Long id;
    private String username;
    private String realName;
    private String phone;
    private String email;
    private Integer status;
}
