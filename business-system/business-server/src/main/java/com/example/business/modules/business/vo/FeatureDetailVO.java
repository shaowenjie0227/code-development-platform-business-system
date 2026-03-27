package com.example.business.modules.business.vo;

import lombok.Data;

import java.util.List;

@Data
public class FeatureDetailVO extends FeatureItemVO {

    private List<FeatureCommentVO> comments;
}
