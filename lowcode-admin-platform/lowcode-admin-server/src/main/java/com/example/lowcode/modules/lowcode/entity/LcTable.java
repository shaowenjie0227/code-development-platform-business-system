package com.example.lowcode.modules.lowcode.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("lc_table")
public class LcTable {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long appId;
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
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;
}
