package com.example.business.modules.business.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LeaveApplyVO {

    private Long id;
    private Long userId;
    private String leaveType;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String reason;
    private Integer auditStatus;
    private LocalDateTime createTime;
}
