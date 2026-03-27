package com.example.lowcode.modules.system.controller;

import com.example.lowcode.common.result.Result;
import com.example.lowcode.modules.system.service.SystemQueryService;
import com.example.lowcode.modules.system.vo.SysAdminVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/system/admin")
public class SystemAdminController {

    private final SystemQueryService systemQueryService;

    public SystemAdminController(SystemQueryService systemQueryService) {
        this.systemQueryService = systemQueryService;
    }

    @GetMapping("/list")
    public Result<List<SysAdminVO>> list() {
        return Result.success(systemQueryService.listAdmins());
    }
}
