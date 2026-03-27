package com.example.business.modules.business.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class FeatureCommentSaveRequest {

    @NotNull(message = "内容ID不能为空")
    private Long featureId;

    @NotBlank(message = "评论内容不能为空")
    private String content;
}
