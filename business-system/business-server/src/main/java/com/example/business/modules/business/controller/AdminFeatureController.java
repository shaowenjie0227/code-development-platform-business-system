package com.example.business.modules.business.controller;

import com.example.business.common.result.Result;
import com.example.business.modules.business.dto.FeatureItemSaveRequest;
import com.example.business.modules.business.service.FeatureItemService;
import com.example.business.modules.business.vo.FeatureItemVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/business/admin/feature")
public class AdminFeatureController {

    private final FeatureItemService featureItemService;

    public AdminFeatureController(FeatureItemService featureItemService) {
        this.featureItemService = featureItemService;
    }

    @PostMapping("/save")
    public Result<Long> save(@Valid @RequestBody FeatureItemSaveRequest request) {
        return Result.success(featureItemService.saveFeatureItem(request));
    }

    @GetMapping("/list")
    public Result<List<FeatureItemVO>> list() {
        return Result.success(featureItemService.listAdminFeatures());
    }
}
