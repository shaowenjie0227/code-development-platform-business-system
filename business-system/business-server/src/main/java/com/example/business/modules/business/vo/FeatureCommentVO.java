package com.example.business.modules.business.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class FeatureCommentVO {

    private Long id;
    private Long featureId;
    private Long userId;
    private String content;
    private LocalDateTime createTime;
}
