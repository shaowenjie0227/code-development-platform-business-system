package com.example.business.modules.business.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class LeaveAuditRequest {

    @NotNull(message = "申请单ID不能为空")
    private Long leaveApplyId;

    @NotNull(message = "审核状态不能为空")
    private Integer auditStatus;

    private String auditRemark;
}
