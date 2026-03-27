package com.example.business.modules.business.controller;

import com.example.business.common.result.Result;
import com.example.business.modules.business.dto.FeatureCommentSaveRequest;
import com.example.business.modules.business.dto.FeatureOrderCreateRequest;
import com.example.business.modules.business.service.FeatureItemService;
import com.example.business.modules.business.vo.FeatureDetailVO;
import com.example.business.modules.business.vo.FeatureItemVO;
import com.example.business.modules.business.vo.FeatureOrderVO;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/business/user/feature")
public class UserFeatureController {

    private final FeatureItemService featureItemService;

    public UserFeatureController(FeatureItemService featureItemService) {
        this.featureItemService = featureItemService;
    }

    @GetMapping("/list")
    public Result<List<FeatureItemVO>> list() {
        return Result.success(featureItemService.listPublishedFeatures());
    }

    @GetMapping("/detail/{featureId}")
    public Result<FeatureDetailVO> detail(@PathVariable Long featureId) {
        return Result.success(featureItemService.getFeatureDetail(featureId));
    }

    @PostMapping("/comment")
    public Result<Long> comment(@Valid @RequestBody FeatureCommentSaveRequest request) {
        return Result.success(featureItemService.addComment(request));
    }

    @PostMapping("/order")
    public Result<Long> order(@Valid @RequestBody FeatureOrderCreateRequest request) {
        return Result.success(featureItemService.createOrder(request));
    }

    @GetMapping("/order/my-list")
    public Result<List<FeatureOrderVO>> myOrders() {
        return Result.success(featureItemService.listCurrentUserOrders());
    }
}
