package com.example.business.modules.business.service;

import com.example.business.modules.business.dto.LeaveApplyCreateRequest;
import com.example.business.modules.business.dto.LeaveAuditRequest;
import com.example.business.modules.business.vo.LeaveApplyVO;

import java.util.List;

public interface LeaveApplyService {

    Long createLeaveApply(LeaveApplyCreateRequest request);

    List<LeaveApplyVO> listCurrentUserApplications();

    List<LeaveApplyVO> listAllApplications();

    void auditLeaveApply(LeaveAuditRequest request);
}
