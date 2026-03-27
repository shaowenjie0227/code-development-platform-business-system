package com.example.business.modules.business.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class FeatureOrderVO {

    private Long id;
    private Long featureId;
    private String orderNo;
    private Integer quantity;
    private BigDecimal amount;
    private String contactName;
    private String contactPhone;
    private String remark;
    private Integer orderStatus;
    private LocalDateTime createTime;
}
