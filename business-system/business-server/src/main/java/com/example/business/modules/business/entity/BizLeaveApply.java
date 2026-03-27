package com.example.business.modules.business.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("biz_leave_apply")
public class BizLeaveApply {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String leaveType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String reason;
    private Integer auditStatus;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;
}
