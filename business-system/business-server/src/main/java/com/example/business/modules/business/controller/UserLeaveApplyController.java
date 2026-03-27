package com.example.business.modules.business.controller;

import com.example.business.common.result.Result;
import com.example.business.modules.business.dto.LeaveApplyCreateRequest;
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
@RequestMapping("/business/user/leave")
public class UserLeaveApplyController {

    private final LeaveApplyService leaveApplyService;

    public UserLeaveApplyController(LeaveApplyService leaveApplyService) {
        this.leaveApplyService = leaveApplyService;
    }

    @PostMapping("/apply")
    public Result<Long> apply(@Valid @RequestBody LeaveApplyCreateRequest request) {
        return Result.success(leaveApplyService.createLeaveApply(request));
    }

    @GetMapping("/my-list")
    public Result<List<LeaveApplyVO>> myList() {
        return Result.success(leaveApplyService.listCurrentUserApplications());
    }
}
