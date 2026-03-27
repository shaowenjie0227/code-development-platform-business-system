package com.example.business.modules.business.dto;

import lombok.Data;

import java.math.BigDecimal;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class FeatureItemSaveRequest {

    private Long id;

    @NotBlank(message = "标题不能为空")
    private String title;

    private String summary;
    private String content;
    private String coverImage;
    private BigDecimal price;

    @NotNull(message = "状态不能为空")
    private Integer status;

    @NotNull(message = "排序不能为空")
    private Integer sortNo;
}
