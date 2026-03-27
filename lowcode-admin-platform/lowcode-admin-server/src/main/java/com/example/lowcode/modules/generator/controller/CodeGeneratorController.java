package com.example.lowcode.modules.generator.controller;

import com.example.lowcode.common.result.Result;
import com.example.lowcode.modules.generator.dto.ExportRequest;
import com.example.lowcode.modules.generator.dto.PublishRequest;
import com.example.lowcode.modules.generator.service.CodeGeneratorService;
import com.example.lowcode.modules.generator.vo.ExportResultVO;
import com.example.lowcode.modules.generator.vo.GeneratorPreviewVO;
import com.example.lowcode.modules.generator.vo.PublishRecordVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/lowcode/generator")
public class CodeGeneratorController {

    private final CodeGeneratorService codeGeneratorService;

    public CodeGeneratorController(CodeGeneratorService codeGeneratorService) {
        this.codeGeneratorService = codeGeneratorService;
    }

    @GetMapping("/preview")
    public Result<GeneratorPreviewVO> preview(@RequestParam Long tableId) {
        return Result.success(codeGeneratorService.preview(tableId));
    }

    @PostMapping("/export")
    public Result<ExportResultVO> export(@Valid @RequestBody ExportRequest request) {
        return Result.success(codeGeneratorService.exportToBusinessSystem(request.getTableId()));
    }

    @PostMapping("/publish")
    public Result<PublishRecordVO> publish(@Valid @RequestBody PublishRequest request) {
        return Result.success(codeGeneratorService.publish(request.getTableId(), request.getArtifactType()));
    }

    @GetMapping("/publish-record/list")
    public Result<List<PublishRecordVO>> listPublishRecords(@RequestParam(required = false) Long tableId) {
        return Result.success(codeGeneratorService.listPublishRecords(tableId));
    }
}
