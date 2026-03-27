package com.example.lowcode.modules.system.controller;

import com.example.lowcode.common.result.Result;
import com.example.lowcode.common.security.LoginUserContext;
import com.example.lowcode.modules.system.service.SystemQueryService;
import com.example.lowcode.modules.system.vo.SysMenuVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/system/menu")
public class SystemMenuController {

    private final SystemQueryService systemQueryService;

    public SystemMenuController(SystemQueryService systemQueryService) {
        this.systemQueryService = systemQueryService;
    }

    @GetMapping("/list")
    public Result<List<SysMenuVO>> list() {
        return Result.success(systemQueryService.listMenus());
    }

    @GetMapping("/current")
    public Result<List<SysMenuVO>> currentAdminMenus() {
        return Result.success(systemQueryService.listCurrentAdminMenus(LoginUserContext.getAdminId()));
    }
}
