package com.example.lowcode.modules.lowcode.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("lc_app")
public class LcApp {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String appCode;
    private String appName;
    private String packageBase;
    private String moduleName;
    private String tablePrefix;
    private String author;
    private Integer status;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;
}
