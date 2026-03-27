package com.example.lowcode.modules.lowcode.controller;

import com.example.lowcode.common.result.Result;
import com.example.lowcode.modules.lowcode.dto.LcFieldSaveRequest;
import com.example.lowcode.modules.lowcode.dto.LcTableCreateRequest;
import com.example.lowcode.modules.lowcode.service.LowCodeMetaService;
import com.example.lowcode.modules.lowcode.vo.LcFieldVO;
import com.example.lowcode.modules.lowcode.vo.LcTableVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@RestController
@RequestMapping("/lowcode/table")
public class LowCodeTableController {

    private final LowCodeMetaService lowCodeMetaService;

    public LowCodeTableController(LowCodeMetaService lowCodeMetaService) {
        this.lowCodeMetaService = lowCodeMetaService;
    }

    @PostMapping("/create")
    public Result<Long> create(@Valid @RequestBody LcTableCreateRequest request) {
        return Result.success(lowCodeMetaService.createTable(request));
    }

    @GetMapping("/list")
    public Result<List<LcTableVO>> list() {
        return Result.success(lowCodeMetaService.listTables());
    }

    @GetMapping("/detail/{tableId}")
    public Result<LcTableVO> detail(@PathVariable Long tableId) {
        return Result.success(lowCodeMetaService.getTableDetail(tableId));
    }

    @PostMapping("/fields/save")
    public Result<Void> saveFields(@RequestParam Long tableId,
                                   @Valid @NotEmpty @RequestBody List<LcFieldSaveRequest> fields) {
        lowCodeMetaService.saveFields(tableId, fields);
        return Result.success();
    }

    @GetMapping("/fields/{tableId}")
    public Result<List<LcFieldVO>> listFields(@PathVariable Long tableId) {
        return Result.success(lowCodeMetaService.listFieldsByTableId(tableId));
    }
}
