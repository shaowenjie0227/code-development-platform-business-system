package com.example.lowcode.modules.lowcode.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("lc_publish_record")
public class LcPublishRecord {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long tableId;
    private String publishVersion;
    private String artifactType;
    private String targetSystem;
    private Integer publishStatus;
    private String artifactPath;
    private LocalDateTime createTime;
}
