package com.example.business.modules.business.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class FeatureItemVO {

    private Long id;
    private String title;
    private String summary;
    private String content;
    private String coverImage;
    private BigDecimal price;
    private Integer status;
    private Integer sortNo;
    private LocalDateTime createTime;
}
