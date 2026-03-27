package com.example.lowcode.modules.lowcode.controller;

import com.example.lowcode.common.result.Result;
import com.example.lowcode.modules.lowcode.dto.LcAppCreateRequest;
import com.example.lowcode.modules.lowcode.service.LowCodeMetaService;
import com.example.lowcode.modules.lowcode.vo.LcAppVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/lowcode/app")
public class LowCodeAppController {

    private final LowCodeMetaService lowCodeMetaService;

    public LowCodeAppController(LowCodeMetaService lowCodeMetaService) {
        this.lowCodeMetaService = lowCodeMetaService;
    }

    @PostMapping("/create")
    public Result<Long> create(@Valid @RequestBody LcAppCreateRequest request) {
        return Result.success(lowCodeMetaService.createApp(request));
    }

    @GetMapping("/list")
    public Result<List<LcAppVO>> list() {
        return Result.success(lowCodeMetaService.listApps());
    }
}
