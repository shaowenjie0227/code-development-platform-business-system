package com.example.lowcode.modules.system.controller;

import com.example.lowcode.common.result.Result;
import com.example.lowcode.modules.system.service.SystemQueryService;
import com.example.lowcode.modules.system.vo.SysRoleVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/system/role")
public class SystemRoleController {

    private final SystemQueryService systemQueryService;

    public SystemRoleController(SystemQueryService systemQueryService) {
        this.systemQueryService = systemQueryService;
    }

    @GetMapping("/list")
    public Result<List<SysRoleVO>> list() {
        return Result.success(systemQueryService.listRoles());
    }
}
