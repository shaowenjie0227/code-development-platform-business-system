package com.example.business.modules.business.controller;

import com.example.business.common.result.Result;
import com.example.business.modules.business.dto.LeaveAuditRequest;
import com.example.business.modules.business.service.LeaveApplyService;
import com.example.business.modules.business.vo.LeaveApplyVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/business/admin/leave")
public class AdminLeaveApplyController {

    private final LeaveApplyService leaveApplyService;

    public AdminLeaveApplyController(LeaveApplyService leaveApplyService) {
        this.leaveApplyService = leaveApplyService;
    }

    @GetMapping("/list")
    public Result<List<LeaveApplyVO>> list() {
        return Result.success(leaveApplyService.listAllApplications());
    }

    @PostMapping("/audit")
    public Result<Void> audit(@Valid @RequestBody LeaveAuditRequest request) {
        leaveApplyService.auditLeaveApply(request);
        return Result.success();
    }
}
